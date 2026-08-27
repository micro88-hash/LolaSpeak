package com.lolaspeak.lolaspeak.database

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.database.entity.practice.SegmentProgress
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

class GrammarConverter {
    @TypeConverter
    fun fromInserts(inserts : List<GrammarResult.Insert>?): String? {
        return inserts?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toInserts(value: String?): List<GrammarResult.Insert>? {
        return value?.let {
            val type = object : TypeToken<List<GrammarResult.Insert>>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromDeletions(items : List<GrammarResult.Deletion>?): String? {
        return items?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toDeletions(value: String?): List<GrammarResult.Deletion>? {
        return value?.let {
            val type = object : TypeToken<List<GrammarResult.Deletion>>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromReplaces(items : List<GrammarResult.Replace>?): String? {
        return items?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toReplaces(value: String?): List<GrammarResult.Replace>? {
        return value?.let {
            val type = object : TypeToken<List<GrammarResult.Replace>>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromEquals(items : List<GrammarResult.Equal>?): String? {
        return items?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toEquals(value: String?): List<GrammarResult.Equal>? {
        return value?.let {
            val type = object : TypeToken<List<GrammarResult.Equal>>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromNativeness(inserts : GrammarResult.Nativeness?): String? {
        return inserts?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toNativeness(value: String?): GrammarResult.Nativeness? {
        return value?.let {
            val type = object : TypeToken<GrammarResult.Nativeness>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromStringArray(inserts : List<String>?): String? {
        return inserts?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toStringArray(value: String?): List<String>? {
        return value?.let {
            val type = object : TypeToken<List<String>>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromFloatArray(inserts : List<Float>?): String? {
        return inserts?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toFloatArray(value: String?): List<Float>? {
        return value?.let {
            val type = object : TypeToken<List<Float>>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromPronunciationResult(results : List<PronunciationResult>?): String? {
        return results?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toPronunciationResult(value: String?): List<PronunciationResult>? {
        return value?.let {
            val type = object : TypeToken<List<PronunciationResult>>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromAlignedText(alignedText : List<AlignedTextItem>?): String? {
        return alignedText?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toAlignedText(value: String?): List<AlignedTextItem>? {
        return value?.let {
            val type = object : TypeToken<List<AlignedTextItem>>() {}.type
            Gson().fromJson(value, type)
        }
    }

    @TypeConverter
    fun fromSegmentProgressList(items: List<SegmentProgress>?): String? {
        return items?.let {
            val gson = GsonBuilder().serializeNulls().create()
            try { gson.toJson(it) } catch (_: Exception) { null }
        }
    }

    @TypeConverter
    fun toSegmentProgressList(value: String?): List<SegmentProgress>? {
        return value?.let {
            val type = object : TypeToken<List<SegmentProgress>>() {}.type
            Gson().fromJson(value, type)
        }
    }
}
