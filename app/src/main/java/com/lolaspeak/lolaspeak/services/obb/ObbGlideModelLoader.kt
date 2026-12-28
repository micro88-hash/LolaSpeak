package com.lolaspeak.lolaspeak.services.obb

import android.content.Context
import com.bumptech.glide.Glide
import com.bumptech.glide.Priority
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.Options
import com.bumptech.glide.load.data.DataFetcher
import com.bumptech.glide.load.model.ModelLoader
import com.bumptech.glide.load.model.ModelLoaderFactory
import com.bumptech.glide.load.model.MultiModelLoaderFactory
import com.bumptech.glide.signature.ObjectKey
import java.io.InputStream

/**
 * Glide loads the images that moved to the OBB (achievements/, first_launch/, language_test/) from the archive.
 * The URIs stay what they were while the images were APK assets (`file:///android_asset/<path>`, they are in the
 * DB content), so no caller has to change: [install] puts this loader in front of Glide's own loaders.
 */
class ObbGlideModelLoader(private val context: Context) : ModelLoader<String, InputStream> {

    override fun handles(model: String): Boolean =
        model.startsWith(ASSET_URI_PREFIX) && ObbAssets.isObbPath(model.removePrefix(ASSET_URI_PREFIX))

    override fun buildLoadData(model: String, width: Int, height: Int, options: Options): ModelLoader.LoadData<InputStream> =
        ModelLoader.LoadData(ObjectKey(model + "@" + ObbAssets.version(context)), Fetcher(context, model.removePrefix(ASSET_URI_PREFIX)))

    private class Fetcher(private val context: Context, private val path: String) : DataFetcher<InputStream> {
        private var stream: InputStream? = null

        override fun loadData(priority: Priority, callback: DataFetcher.DataCallback<in InputStream>) {
            try {
                stream = ObbAssets.open(context, path)
                callback.onDataReady(stream)
            } catch (e: Exception) {
                callback.onLoadFailed(e)
            }
        }

        override fun cleanup() {
            runCatching { stream?.close() }
        }

        override fun cancel() = Unit
        override fun getDataClass(): Class<InputStream> = InputStream::class.java
        override fun getDataSource(): DataSource = DataSource.LOCAL
    }

    class Factory(private val context: Context) : ModelLoaderFactory<String, InputStream> {
        override fun build(multiFactory: MultiModelLoaderFactory): ModelLoader<String, InputStream> =
            ObbGlideModelLoader(context)

        override fun teardown() = Unit
    }

    companion object {
        const val ASSET_URI_PREFIX = "file:///android_asset/"

        fun install(context: Context) {
            Glide.get(context).registry.prepend(String::class.java, InputStream::class.java, Factory(context.applicationContext))
        }
    }
}
