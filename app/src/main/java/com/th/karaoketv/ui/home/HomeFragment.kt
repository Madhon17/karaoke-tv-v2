package com.th.karaoketv.ui.home

import android.os.Bundle
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.lifecycle.lifecycleScope
import com.th.karaoketv.data.repository.YoutubeRepository
import kotlinx.coroutines.launch
import android.content.Intent
import com.th.karaoketv.ui.detail.VideoDetailActivity
import com.th.karaoketv.core.ComponentManager

class HomeFragment : BrowseSupportFragment() {

    private val rowsAdapter =
        ArrayObjectAdapter(ListRowPresenter())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        title = "Karaoke TV"

        headersState = HEADERS_DISABLED
        isHeadersTransitionOnBackEnabled = false

        adapter = rowsAdapter

        setOnItemViewClickedListener { _, item, _, _ ->

            val video = item as? VideoItem
                ?: return@setOnItemViewClickedListener

            val intent = Intent(
                requireContext(),
                VideoDetailActivity::class.java
            )

            intent.putExtra(
                "title",
                video.title
            )

            intent.putExtra(
                "videoId",
                video.videoId
            )

            startActivity(intent)
        }

        loadYoutubeVideos()
        checkComponents()
    }

    private fun checkComponents() {

        val status =
            ComponentManager
                .getYtDlpStatus(
                    requireContext()
                )

        android.util.Log.d(
            "COMPONENT",
            "YT-DLP STATUS = $status"
        )
    }

    private fun loadYoutubeVideos() {

        lifecycleScope.launch {

            try {

                val repository = YoutubeRepository()

                val result = repository.search("Peterpan")

                val cardPresenter = VideoCardPresenter()

                val listAdapter =
                    ArrayObjectAdapter(cardPresenter)

                result?.items?.forEach { item ->

                    val videoId =
                        item.id.videoId ?: return@forEach

                    listAdapter.add(
                        VideoItem(
                            videoId = videoId,
                            title = item.snippet.title,
                            thumbnailUrl = item.snippet
                                .thumbnails
                                .medium
                                .url
                        )
                    )
                }

                rowsAdapter.clear()

                rowsAdapter.add(
                    ListRow(
                        HeaderItem(0, "Trending"),
                        listAdapter
                    )
                )

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
}