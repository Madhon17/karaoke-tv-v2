package com.th.karaoketv.ui.player

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.th.karaoketv.R

class PlayerActivity : Activity() {

    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_player)

        val playerView =
            findViewById<PlayerView>(
                R.id.playerView
            )

        player = ExoPlayer.Builder(this)
            .build()

        playerView.player = player

        val mediaItem =
            MediaItem.fromUri(
                Uri.parse(
                    "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4"
                )
            )

        player?.setMediaItem(mediaItem)

        player?.prepare()

        player?.playWhenReady = true
    }

    override fun onStop() {
        super.onStop()

        player?.release()
        player = null
    }
}