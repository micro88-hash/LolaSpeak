package com.lolaspeak.lolaspeak.modules.chatpractice.networking

import com.google.gson.GsonBuilder
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class ChatPracticeNetworking(
    private val apiService: NetworkApiService,
) : ChatPracticeNetworkingInput {

    override suspend fun deleteChat(chatId: Int, difficulty: String): OkResponse? {
        return try {
            apiService.deleteChat(chatId, difficulty)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun deleteFreeSpeakingChat(topicId: Int, isUser: Boolean): OkResponse? {
        return try {
            apiService.deleteFreeSpeakingChat(topicId, if (isUser) 1 else 0)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun freeSpeakingHint(request: FreeSpeakingHintRequest, isUser: Boolean): StringResponse? {
        return try {
            apiService.freeSpeakingHint(request, if (isUser) 1 else 0)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun freeSpeakingTranslate(request: FreeSpeakingTranslateRequest): StringResponse? {
        return try {
            apiService.freeSpeakingTranslate(request)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getChatDetails(chatId: Int, difficulty: String): ChatDetails? {
        return try {
            apiService.getChatDetails(chatId, difficulty)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getFreeSpeakingChatDetails(topicId: Int, isUser: Boolean): FreeSpeakingChatDetails? {
        return try {
            apiService.getFreeSpeakingChatDetails(topicId, if (isUser) 1 else 0)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun saveChatPhraseProgress(
        params: RegularChatProgressRequestParams,
    ): ChatPhraseProgressResponse? {
        val audioPart = if (params.audioPath.isNotEmpty()) {
            val file = File(params.audioPath)
            MultipartBody.Part.createFormData(
                "audio",
                file.name,
                file.asRequestBody("audio/*".toMediaType()),
            )
        } else {
            null
        }
        val videoPart = if (params.videoPath.isNotEmpty()) {
            val file = File(params.videoPath)
            MultipartBody.Part.createFormData(
                "video",
                file.name,
                file.asRequestBody("video/*".toMediaType()),
            )
        } else {
            null
        }
        val previewPart = if (params.previewPath.isNotEmpty()) {
            val file = File(params.previewPath)
            MultipartBody.Part.createFormData(
                "preview",
                file.name,
                file.asRequestBody("image/*".toMediaType()),
            )
        } else {
            null
        }
        val intonationPart = if (params.intonationImagePath.isNotEmpty()) {
            val file = File(params.intonationImagePath)
            MultipartBody.Part.createFormData(
                "intonation",
                file.name,
                file.asRequestBody("image/*".toMediaType()),
            )
        } else {
            null
        }

        val textPlain = "text/plain".toMediaType()
        val gson = GsonBuilder().serializeNulls().create()
        val paramsMap = LinkedHashMap<String, RequestBody>()

        paramsMap["recognized_string"] = params.recognizedString.toRequestBody(textPlain)
        paramsMap["quality"] = params.quality.toString().toRequestBody(textPlain)

        val challengeId = params.challengeId
        if (challengeId != null) {
            paramsMap["challenge_id"] = challengeId.toString().toRequestBody(textPlain)
        }

        val phonemesProbabilities = params.phonemesProbabilities
        if (phonemesProbabilities != null && phonemesProbabilities.isNotEmpty()) {
            try {
                paramsMap["phonemes_probabilities"] = gson.toJson(phonemesProbabilities).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
        }

        val pronunciationResult = params.pronunciationResult
        if (pronunciationResult != null && pronunciationResult.isNotEmpty()) {
            try {
                paramsMap["pronunciation_result"] = gson.toJson(pronunciationResult).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
        }

        val grammarResult = params.grammarResult
        if (grammarResult != null) {
            paramsMap["guided_speaking_corrected_text"] =
                grammarResult.correctedSentence.toRequestBody(textPlain)
            paramsMap["guided_speaking_similarity"] =
                grammarResult.similarity.toString().toRequestBody(textPlain)
            try {
                paramsMap["guided_speaking_inserts"] =
                    gson.toJson(grammarResult.inserts).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_deletions"] =
                    gson.toJson(grammarResult.deletions).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_replaces"] =
                    gson.toJson(grammarResult.replaces).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_equals"] =
                    gson.toJson(grammarResult.equals).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_recognized_sentence_list"] =
                    gson.toJson(grammarResult.recognizedSentenceList).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["guided_speaking_improved_sentence_list"] =
                    gson.toJson(grammarResult.improvedSentenceList).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
        }

        return try {
            apiService.saveChatPhraseProgress(
                params.phraseId,
                params.chatDifficulty,
                audioPart,
                videoPart,
                previewPart,
                intonationPart,
                paramsMap,
            )
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun saveFreeSpeakingProgress(
        params: FreeSpeakingChatProgressRequestParams,
    ): FreeSpeakingProgressResponse? {
        val audioPart = if (params.audioPath.isNotEmpty()) {
            val file = File(params.audioPath)
            MultipartBody.Part.createFormData(
                "audio",
                file.name,
                file.asRequestBody("audio/*".toMediaType()),
            )
        } else {
            null
        }
        val videoPart = if (params.videoPath.isNotEmpty()) {
            val file = File(params.videoPath)
            MultipartBody.Part.createFormData(
                "video",
                file.name,
                file.asRequestBody("video/*".toMediaType()),
            )
        } else {
            null
        }
        val previewPart = if (params.previewPath.isNotEmpty()) {
            val file = File(params.previewPath)
            MultipartBody.Part.createFormData(
                "preview",
                file.name,
                file.asRequestBody("image/*".toMediaType()),
            )
        } else {
            null
        }

        val textPlain = "text/plain".toMediaType()
        val gson = GsonBuilder().serializeNulls().create()
        val paramsMap = LinkedHashMap<String, RequestBody>()

        paramsMap["message"] = params.recognizedString.toRequestBody(textPlain)
        paramsMap["quality"] = params.quality.toString().toRequestBody(textPlain)

        val grammarResult = params.grammarResult
        if (grammarResult != null) {
            paramsMap["corrected_text"] = grammarResult.correctedSentence.toRequestBody(textPlain)
            paramsMap["similarity"] = grammarResult.similarity.toString().toRequestBody(textPlain)
            val goalCompleted = grammarResult.goalCompleted
            if (goalCompleted != null) {
                paramsMap["task_completed"] = goalCompleted.toString().toRequestBody(textPlain)
            }
            try {
                paramsMap["inserts"] = gson.toJson(grammarResult.inserts).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["deletions"] = gson.toJson(grammarResult.deletions).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["replaces"] = gson.toJson(grammarResult.replaces).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["equals"] = gson.toJson(grammarResult.equals).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["recognized_sentence_list"] =
                    gson.toJson(grammarResult.recognizedSentenceList).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["improved_sentence_list"] =
                    gson.toJson(grammarResult.improvedSentenceList).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
            try {
                paramsMap["nativeness"] = gson.toJson(grammarResult.nativeness).toRequestBody(textPlain)
            } catch (_: Exception) {
            }
        }

        return try {
            apiService.saveFreeSpeakingProgress(
                params.chatId,
                audioPart,
                videoPart,
                previewPart,
                paramsMap,
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
