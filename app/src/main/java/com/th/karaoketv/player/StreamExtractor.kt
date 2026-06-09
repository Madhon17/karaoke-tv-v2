package com.th.karaoketv.player

object StreamExtractor {

    suspend fun extractStreamUrl(
        videoId: String
    ): String {

        // Nanti diganti dengan yt-dlp
        return "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4"
    }
}