package com.lolaspeak.lolaspeak.modules.levelcheck

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckResultRow
import com.lolaspeak.lolaspeak.databinding.ActivityLevelCheckBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity
import com.lolaspeak.lolaspeak.networking.NetworkApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * The level check of the latest app (after the first-launch questionnaire, before "What you can expect"):
 * "Welcome! Let's confirm your level", 9 questions from A1 to B2, then "Your level is set". The questions come from
 * the DB (asset_json level_check/questions.json) and every run is saved in level_check_result after each answer.
 * When the run is completed the app's English level is set from the result.
 *
 * Started with the extras of [EstimatedResultsActivity]; it passes them on ([EstimatedResultsActivity.USER_LEVEL_EXTRA]
 * replaced by the level found here).
 */
class LevelCheckActivity : LocalizedActivity() {

    private lateinit var binding: ActivityLevelCheckBinding
    private var session: LevelCheckSession? = null
    private var stage = Stage.INTRO
    private var answering = false
    private val saveLock = Mutex()

    private enum class Stage { INTRO, QUESTIONS, RESULT }

    private val service get() = NetworkApi.INSTANCE.service

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLevelCheckBinding.inflate(layoutInflater)
        setContentView(binding.root)
        configureView()
        loadContent()
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = close()
        })
    }

    private fun configureView() = with(binding) {
        levelCheckButton.background = BackgroundFactory.primaryButton(this@LevelCheckActivity)
        levelCheckButton.isEnabled = false
        levelCheckCard.background = BackgroundFactory.listItemNormal(this@LevelCheckActivity, 24f)
        levelCheckGrowth.todayLabel = getString(R.string.level_check_result_today)
        levelCheckButton.setOnClickListener {
            when (stage) {
                Stage.INTRO -> startQuestions()
                Stage.RESULT -> openEstimatedResults(session?.appLevel?.name)
                Stage.QUESTIONS -> Unit
            }
        }
        levelCheckClose.setOnClickListener { close() }
        levelCheckFlag.setOnClickListener {
            session?.flagCurrent()
            levelCheckFlag.alpha = 1f
            Toast.makeText(this@LevelCheckActivity, R.string.level_check_flagged, Toast.LENGTH_SHORT).show()
        }
        levelCheckDontKnow.setOnClickListener { answer(null) }
    }

    private fun loadContent() {
        lifecycleScope.launch {
            val content = runCatching { withContext(Dispatchers.IO) { service.getLevelCheckContent() } }
                .onFailure { Log.e(TAG, "level check content", it) }
                .getOrNull()
            if (content == null || content.questions.isEmpty()) {
                // nothing to ask: go on with the level the user chose
                openEstimatedResults(null)
                return@launch
            }
            session = LevelCheckSession(content, intent.getStringExtra(EstimatedResultsActivity.USER_LEVEL_EXTRA))
            binding.levelCheckButton.isEnabled = true
        }
    }

    private fun startQuestions() {
        val session = session ?: return
        stage = Stage.QUESTIONS
        with(binding) {
            levelCheckIntro.visibility = View.GONE
            levelCheckButton.visibility = View.GONE
            levelCheckQuestion.visibility = View.VISIBLE
            levelCheckProgress.visibility = View.VISIBLE
            levelCheckFlag.visibility = View.VISIBLE
        }
        save(session.toRow(LevelCheckResultRow.STATUS_STARTED))
        showQuestion(animate = false)
    }

    private fun showQuestion(animate: Boolean) {
        val session = session ?: return
        val item = session.current ?: return
        answering = false
        with(binding) {
            levelCheckProgress.progress = session.position * 100 / session.total
            levelCheckFlag.alpha = 0.7f
            levelCheckType.text = item.label
            levelCheckPrompt.text = getString(R.string.level_check_quote, item.question.prompt)
            levelCheckOptions.removeAllViews()
            item.options.forEachIndexed { index, option ->
                levelCheckOptions.addView(optionView(option) { answer(index) })
            }
            levelCheckDontKnow.isEnabled = true
            if (animate) {
                val width = root.width.toFloat()
                val content = listOf(levelCheckType, levelCheckPrompt, levelCheckOptions)
                content.forEach {
                    it.translationX = width
                    it.animate().translationX(0f).setDuration(SLIDE_MS).start()
                }
            }
        }
    }

    private fun optionView(text: String, onClick: () -> Unit): TextView {
        val view = TextView(this)
        view.text = text
        view.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
        view.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14f)
        view.gravity = Gravity.START or Gravity.CENTER_VERTICAL
        view.textAlignment = View.TEXT_ALIGNMENT_VIEW_START
        view.setPadding(dp(16), 0, dp(16), 0)
        view.background = BackgroundFactory.listItemNormal(this, 16f)
        view.isClickable = true
        view.setOnClickListener { onClick() }
        view.layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(58)).apply {
            bottomMargin = dp(10)
        }
        return view
    }

    /** [optionIndex] null = "I don't know". Shows right / wrong, saves the run, then the next question or the result. */
    private fun answer(optionIndex: Int?) {
        val session = session ?: return
        if (answering || stage != Stage.QUESTIONS) return
        answering = true
        val item = session.current ?: return
        session.answer(optionIndex)
        with(binding) {
            levelCheckDontKnow.isEnabled = false
            for (i in 0 until levelCheckOptions.childCount) {
                val view = levelCheckOptions.getChildAt(i)
                view.isClickable = false
                view.background = when (i) {
                    item.correctIndex -> BackgroundFactory.listItemCorrect(this@LevelCheckActivity, 16f)
                    optionIndex -> BackgroundFactory.listItemIncorrect(this@LevelCheckActivity, 16f)
                    else -> view.background
                }
            }
            levelCheckProgress.progress = session.position * 100 / session.total
        }
        val finished = session.isFinished
        val row = if (finished) {
            session.toRow(LevelCheckResultRow.STATUS_COMPLETED, System.currentTimeMillis())
        } else {
            session.toRow(LevelCheckResultRow.STATUS_STARTED)
        }
        save(row)
        if (finished) applyLevel(session.appLevel.name)
        binding.root.postDelayed({
            if (isFinishing || isDestroyed) return@postDelayed
            if (finished) showResult() else showQuestion(animate = true)
        }, FEEDBACK_MS)
    }

    private fun showResult() {
        val session = session ?: return
        stage = Stage.RESULT
        with(binding) {
            levelCheckQuestion.visibility = View.GONE
            levelCheckProgress.visibility = View.INVISIBLE
            levelCheckFlag.visibility = View.INVISIBLE
            levelCheckResult.visibility = View.VISIBLE
            levelCheckMessage.text = getString(resultMessage(session.cefrLevel))
            levelCheckButton.text = getString(R.string.level_check_start_path)
            levelCheckButton.visibility = View.VISIBLE
            levelCheckGrowth.post { levelCheckGrowth.animateIn() }
        }
    }

    private fun resultMessage(cefr: String): Int = when (cefr) {
        "A1" -> R.string.level_check_result_a1
        "A2" -> R.string.level_check_result_a2
        "B1" -> R.string.level_check_result_b1
        "B2" -> R.string.level_check_result_b2
        else -> R.string.level_check_result_c1
    }

    /** X / back: a started run is kept as skipped; the user keeps the level chosen in the questionnaire. */
    private fun close() {
        val session = session
        when {
            stage == Stage.RESULT -> openEstimatedResults(session?.appLevel?.name)
            session != null && stage == Stage.QUESTIONS && !session.isFinished -> {
                save(session.toRow(LevelCheckResultRow.STATUS_SKIPPED, System.currentTimeMillis()))
                openEstimatedResults(null)
            }
            else -> openEstimatedResults(null)
        }
    }

    /** Saves in order (the first save creates the row and gives its id to the next ones). */
    private fun save(row: LevelCheckResultRow) {
        val session = session ?: return
        lifecycleScope.launch(Dispatchers.IO + NonCancellable) {
            saveLock.withLock {
                runCatching { service.saveLevelCheckResult(row.copy(id = session.rowId)) }
                    .onSuccess { id -> if (session.rowId == 0L) session.rowId = id }
                    .onFailure { Log.e(TAG, "save level check result", it) }
            }
        }
    }

    private fun applyLevel(appLevel: String) {
        lifecycleScope.launch(Dispatchers.IO + NonCancellable) {
            saveLock.withLock {
                runCatching { service.applyLevelCheckLevel(appLevel) }
                    .onFailure { Log.e(TAG, "apply level", it) }
            }
        }
        val level = session?.appLevel ?: return
        val intent = Intent(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED)
        intent.putExtra(EnglishLevelActivity.SELECTED_ENGLISH_LEVEL_EXTRA, level)
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }

    /** Goes on to "What you can expect" with the questionnaire's extras; [appLevel] replaces the level when set. */
    private fun openEstimatedResults(appLevel: String?) {
        if (isFinishing) return
        val next = Intent(this, EstimatedResultsActivity::class.java)
        intent.extras?.let { next.putExtras(it) }
        if (appLevel != null) next.putExtra(EstimatedResultsActivity.USER_LEVEL_EXTRA, appLevel)
        startActivity(next)
        finish()
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    companion object {
        private const val TAG = "LevelCheck"
        private const val FEEDBACK_MS = 1000L
        private const val SLIDE_MS = 250L
    }
}
