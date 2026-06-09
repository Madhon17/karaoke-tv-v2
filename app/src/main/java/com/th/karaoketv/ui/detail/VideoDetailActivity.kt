package com.th.karaoketv.ui.detail

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.th.karaoketv.R
import com.th.karaoketv.ui.player.PlayerActivity

class VideoDetailActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_video_detail)

        val title =
            intent.getStringExtra("title") ?: ""

        val videoId =
            intent.getStringExtra("videoId") ?: ""

        findViewById<TextView>(R.id.tvTitle)
            .text = title

        findViewById<TextView>(R.id.tvVideoId)
            .text = videoId

        findViewById<Button>(R.id.btnPlay)
            .setOnClickListener {

                val playerIntent =
                    Intent(
                        this,
                        PlayerActivity::class.java
                    )

                playerIntent.putExtra(
                    "title",
                    title
                )

                playerIntent.putExtra(
                    "videoId",
                    videoId
                )

                startActivity(playerIntent)
            }
    }
}