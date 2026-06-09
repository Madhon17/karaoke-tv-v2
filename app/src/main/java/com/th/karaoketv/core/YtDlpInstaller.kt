package com.th.karaoketv.core

import android.content.Context

object YtDlpInstaller {

    private const val YT_DLP_URL =
        "URL_NANTI_KITA_ISI"

    fun install(
        context: Context
    ): Boolean {

        return try {

            val ytDlpFile =
                BinaryManager
                    .getYtDlpFile(context)

            if (ytDlpFile.exists()) {
                return true
            }

            Downloader.downloadFile(
                YT_DLP_URL,
                ytDlpFile
            )

            ytDlpFile.setExecutable(
                true
            )

            true

        } catch (e: Exception) {

            e.printStackTrace()

            false
        }
    }
}