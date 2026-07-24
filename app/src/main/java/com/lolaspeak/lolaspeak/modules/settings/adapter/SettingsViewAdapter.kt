package com.lolaspeak.lolaspeak.modules.settings.adapter

import android.animation.ObjectAnimator
import android.content.res.Resources
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.NumberPicker
import android.widget.TimePicker
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SettingCellAuthorizationBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellButtonBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellNotificationBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellToggleButtonBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellVersionBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime

class SettingsViewAdapter(
    private val data: List<SettingsItem>,
    private val packageName: String,
    private val listener: Listener
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var authorizationButtonIsLoading = false

    interface AuthorizationListener {
        fun onSubmit(email: String)
        fun onLogout()
    }

    interface NotificationListener {
        fun onNotificationToggleChanged(value: Boolean)
        fun onNotificationTimeChanged(time: DailyNotificationTime)
    }

    interface Listener {
        fun onFamilyPlanButtonClicked()
        fun onFamilyPlanToggleButtonClicked()
        fun onGiveAGiftButtonClicked()
        fun onPurchasedGiftsButtonClicked()
        fun onGiftActivationButtonClicked()
        fun onChangeDifficultyButtonClicked()
        fun onChangeLanguageButtonClicked()
        fun onJourneySettingsButtonClicked()
        fun onAddWidgetButtonClicked()
        fun onIssueButtonClicked()
        fun onInviteFriendButtonClicked()
        fun onLeaveReviewButtonClicked()
        fun onFaqButtonClicked()
        fun onTermsButtonClicked()
        fun onCancelSubscriptionButtonClicked()
        fun onDeleteAccountButtonClicked()
        fun onAuthorizeButtonClicked(email: String, packageName: String)
        fun onLogoutButtonClicked()
        fun onNotificationToggleChanged(value: Boolean)
        fun onNotificationTimeChanged(time: DailyNotificationTime)
        fun onVersionClicked(text: String)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            SettingsItem.ItemType.AUTHORIZATION.intValue ->
                AuthorizationViewHolder(SettingCellAuthorizationBinding.inflate(inflater, parent, false))
            SettingsItem.ItemType.BUTTON.intValue ->
                ButtonViewHolder(SettingCellButtonBinding.inflate(inflater, parent, false))
            SettingsItem.ItemType.TOGGLE_BUTTON.intValue ->
                ToggleButtonViewHolder(SettingCellToggleButtonBinding.inflate(inflater, parent, false))
            SettingsItem.ItemType.NOTIFICATION.intValue ->
                PushNotificationHolder(SettingCellNotificationBinding.inflate(inflater, parent, false))
            SettingsItem.ItemType.VERSION.intValue ->
                VersionViewHolder(SettingCellVersionBinding.inflate(inflater, parent, false))
            else -> throw IllegalStateException("viewType $viewType does not satisfy SettingsItem.ItemType enum")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val settingsItem = data[position]
        if (holder is AuthorizationViewHolder && settingsItem is SettingsItem.Authorization) {
            holder.bind(
                settingsItem,
                authorizationButtonIsLoading,
                object : AuthorizationListener {
                    override fun onSubmit(email: String) {
                        listener.onAuthorizeButtonClicked(email, packageName)
                    }

                    override fun onLogout() {
                        listener.onLogoutButtonClicked()
                    }
                }
            )
        }
        if (holder is ButtonViewHolder && settingsItem is SettingsItem.Button) {
            holder.bind(settingsItem) { action ->
                when (action) {
                    SettingsItem.ButtonAction.FAMILY_PLAN -> listener.onFamilyPlanButtonClicked()
                    SettingsItem.ButtonAction.GIVE_A_GIFT -> listener.onGiveAGiftButtonClicked()
                    SettingsItem.ButtonAction.PURCHASED_GIFTS -> listener.onPurchasedGiftsButtonClicked()
                    SettingsItem.ButtonAction.GIFT_ACTIVATION -> listener.onGiftActivationButtonClicked()
                    SettingsItem.ButtonAction.DIFFICULTY -> listener.onChangeDifficultyButtonClicked()
                    SettingsItem.ButtonAction.LANGUAGE -> listener.onChangeLanguageButtonClicked()
                    SettingsItem.ButtonAction.JOURNEY_SETTINGS -> listener.onJourneySettingsButtonClicked()
                    SettingsItem.ButtonAction.WIDGET -> listener.onAddWidgetButtonClicked()
                    SettingsItem.ButtonAction.FAQ -> listener.onFaqButtonClicked()
                    SettingsItem.ButtonAction.TERMS -> listener.onTermsButtonClicked()
                    SettingsItem.ButtonAction.ISSUE -> listener.onIssueButtonClicked()
                    SettingsItem.ButtonAction.INVITE -> listener.onInviteFriendButtonClicked()
                    SettingsItem.ButtonAction.LEAVE_REVIEW -> listener.onLeaveReviewButtonClicked()
                    SettingsItem.ButtonAction.CANCEL_SUBSCRIPTION -> listener.onCancelSubscriptionButtonClicked()
                    SettingsItem.ButtonAction.DELETE_ACCOUNT -> listener.onDeleteAccountButtonClicked()
                }
            }
        }
        if (holder is ToggleButtonViewHolder && settingsItem is SettingsItem.ToggleButton) {
            holder.bind(settingsItem) { action, _ ->
                when (action) {
                    SettingsItem.ToggleButtonAction.FAMILY_PLAN -> listener.onFamilyPlanToggleButtonClicked()
                }
            }
        }
        if (holder is PushNotificationHolder && settingsItem is SettingsItem.PushNotification) {
            holder.bind(
                settingsItem,
                object : NotificationListener {
                    override fun onNotificationToggleChanged(value: Boolean) {
                        listener.onNotificationToggleChanged(value)
                    }

                    override fun onNotificationTimeChanged(time: DailyNotificationTime) {
                        listener.onNotificationTimeChanged(time)
                    }
                }
            )
        }
        if (holder is VersionViewHolder && settingsItem is SettingsItem.Version) {
            holder.bind(
                settingsItem.versionCode,
                settingsItem.versionName,
                settingsItem.userID
            ) {
                listener.onVersionClicked(
                    "Application version: ${settingsItem.versionName}. \n" +
                        "Version code: ${settingsItem.versionCode} \n" +
                        "User ID: ${settingsItem.userID}"
                )
            }
        }
    }

    override fun getItemCount(): Int = data.size

    override fun getItemViewType(position: Int): Int = data[position].type.intValue

    fun displayAuthorizationButtonLoader(isLoading: Boolean) {
        authorizationButtonIsLoading = isLoading
        val index = data.indexOfFirst { it.type == SettingsItem.ItemType.AUTHORIZATION }
        notifyItemChanged(index)
    }

    class VersionViewHolder(
        private val binding: SettingCellVersionBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(versionCode: Int, versionName: String, userID: String, onClick: () -> Unit) {
            itemView.setOnClickListener {
                onClick()
            }
            binding.userIDLabel.text = "ID $userID"
            binding.versionCodeLabel.text = "Version $versionName ($versionCode)"
        }
    }

    class AuthorizationViewHolder(
        private val binding: SettingCellAuthorizationBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private var logoutOpened = false

        init {
            if (itemView.context != null) {
                binding.continueButton.background = BackgroundFactory.primaryButton(itemView.context)
                binding.textEdit.background = BackgroundFactory.textInput(itemView.context)
            }
        }

        fun bind(data: SettingsItem.Authorization, isLoading: Boolean, listener: AuthorizationListener) {
            if (binding.textEdit.isFocused) {
                binding.textEdit.clearFocus()
            }
            binding.logoutButton.setOnClickListener {
                listener.onLogout()
            }
            binding.authorizedButton.setOnClickListener {
                val sign = itemView.resources.layoutDirectionSign
                if (logoutOpened) {
                    ObjectAnimator.ofFloat(
                        binding.authorizedButton,
                        "translationX",
                        -binding.logoutButton.width * sign.toFloat(),
                        0f
                    ).start()
                    ObjectAnimator.ofFloat(
                        binding.logoutButton,
                        "translationX",
                        -binding.logoutButton.width * sign.toFloat(),
                        0f
                    ).start()
                } else {
                    ObjectAnimator.ofFloat(
                        binding.authorizedButton,
                        "translationX",
                        0f,
                        -binding.logoutButton.width * sign.toFloat()
                    ).start()
                    ObjectAnimator.ofFloat(
                        binding.logoutButton,
                        "translationX",
                        0f,
                        -binding.logoutButton.width * sign.toFloat()
                    ).start()
                }
                logoutOpened = !logoutOpened
            }
            binding.continueButton.setOnClickListener {
                onSubmitEmail(listener)
            }
            binding.textEdit.setOnEditorActionListener { _, actionId, _ ->
                if (actionId == EditorInfo.IME_ACTION_DONE) {
                    onSubmitEmail(listener)
                    true
                } else false
            }
            if (data.isAuthorized) {
                val email = data.email ?: return
                binding.authorizationContainer.visibility = View.GONE
                binding.authorizedContainer.visibility = View.VISIBLE
                binding.emailText.text = email
            } else {
                //binding.authorizationContainer.visibility = View.VISIBLE
                //binding.authorizedContainer.visibility = View.GONE
                // TODO: sign-out enable to log out anonymous sign-in
                binding.authorizationContainer.visibility = View.GONE
                binding.authorizedContainer.visibility = View.VISIBLE
                if (isLoading) {
                    if (itemView.context != null) {
                        binding.continueButton.background =
                            BackgroundFactory.primaryButtonLoading(itemView.context)
                    }
                    binding.progressButton.visibility = View.VISIBLE
                    binding.continueButton.isEnabled = false
                    binding.continueButton.text = ""
                } else {
                    if (itemView.context != null) {
                        binding.continueButton.background = BackgroundFactory.primaryButton(itemView.context)
                    }
                    binding.progressButton.visibility = View.GONE
                    binding.continueButton.isEnabled = true
                    binding.continueButton.text = itemView.resources.getString(R.string.common_continue)
                }
            }
        }

        private fun onSubmitEmail(listener: AuthorizationListener) {
            listener.onSubmit(binding.textEdit.text.toString())
            itemView.hideKeyboard()
        }
    }

    class ButtonViewHolder(
        private val binding: SettingCellButtonBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(data: SettingsItem.Button, onClick: (SettingsItem.ButtonAction) -> Unit) {
            binding.buttonLabelWhite.visibility = if (data.gradient) View.GONE else View.VISIBLE
            binding.buttonLabelGradient.visibility = if (data.gradient) View.VISIBLE else View.GONE
            binding.buttonLabelWhite.text = data.title
            binding.buttonLabelGradient.text = data.title
            itemView.setOnClickListener {
                onClick(data.action)
            }
        }
    }

    class ToggleButtonViewHolder(
        private val binding: SettingCellToggleButtonBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(
            data: SettingsItem.ToggleButton,
            onToggleButtonChanged: (SettingsItem.ToggleButtonAction, Boolean) -> Unit
        ) {
            binding.buttonSwitch.text = data.title
            binding.buttonSwitch.isChecked = data.isChecked
            binding.buttonSwitch.setOnCheckedChangeListener { _, isChecked ->
                onToggleButtonChanged(data.action, isChecked)
            }
        }
    }

    class PushNotificationHolder(
        private val binding: SettingCellNotificationBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.timePicker.setIs24HourView(true)
            setupHoursAndMinutes()
        }

        private fun setupHoursAndMinutes() {
            val hourView = binding.timePicker.findViewById<View>(
                Resources.getSystem().getIdentifier("hour", "id", "android")
            )
            if (hourView is NumberPicker) {
                hourView.minValue = 0
                hourView.maxValue = 23
                hourView.displayedValues = HOURS.toTypedArray()
            }
            val minuteView = binding.timePicker.findViewById<View>(
                Resources.getSystem().getIdentifier("minute", "id", "android")
            )
            if (minuteView is NumberPicker) {
                minuteView.minValue = 0
                minuteView.maxValue = 3
                minuteView.displayedValues = MINUTES.toTypedArray()
            }
        }

        fun bind(data: SettingsItem.PushNotification, listener: NotificationListener) {
            val hoursText = if (data.time.hours > 9) {
                data.time.hours.toString()
            } else {
                "0" + data.time.hours
            }
            val minutesText = if (data.time.minutes > 9) {
                data.time.minutes.toString()
            } else {
                "0" + data.time.minutes
            }
            binding.timeLabel.text = "$hoursText:$minutesText"
            binding.timePicker.hour = data.time.hours
            binding.timePicker.minute = data.time.minutes / MINUTES_INTERVAL
            binding.timePicker.setOnTimeChangedListener { _, hourOfDay, minuteIndex ->
                val minutes = minuteIndex * MINUTES_INTERVAL
                val hourLabel = if (hourOfDay > 9) {
                    hourOfDay.toString()
                } else {
                    "0$hourOfDay"
                }
                val minuteLabel = if (minutes > 9) {
                    minutes.toString()
                } else {
                    "0$minutes"
                }
                binding.timeLabel.text = "$hourLabel:$minuteLabel"
                listener.onNotificationTimeChanged(DailyNotificationTime(hourOfDay, minutes))
            }
            binding.notificationSwitch.isChecked = data.isEnabled
            binding.notificationSwitch.setOnCheckedChangeListener { _, isChecked ->
                listener.onNotificationToggleChanged(isChecked)
                updatePushTimeSettingVisibility(isChecked)
            }
            binding.pushTimeSetting.setOnClickListener {
                binding.timePicker.visibility =
                    if (binding.timePicker.visibility == View.GONE) View.VISIBLE else View.GONE
            }
            updatePushTimeSettingVisibility(data.isEnabled)
        }

        private fun updatePushTimeSettingVisibility(isEnabled: Boolean) {
            if (isEnabled) {
                binding.pushTimeSetting.visibility = View.VISIBLE
            } else {
                binding.pushTimeSetting.visibility = View.GONE
                binding.timePicker.visibility = View.GONE
            }
        }

        companion object {
            const val MINUTES_INTERVAL = 15
            val MINUTES = listOf("00", "15", "30", "45")
            val HOURS = listOf(
                "00", "01", "02", "03", "04", "05", "06", "07", "08", "09",
                "10", "11", "12", "13", "14", "15", "16", "17", "18", "19",
                "20", "21", "22", "23"
            )
        }
    }
}
