package com.th.karaoketv.core

import java.io.File
import java.net.URL

object Downloader {

    fun downloadFile(
        url: String,
        destination: File
    ) {

        URL(url)
            .openStream()
            .use { input ->

                destination.outputStream()
                    .use { output ->

                        input.copyTo(output)
                    }
            }
    }
}