package com.th.karaoketv.core

import android.content.Context
import java.io.File

object BinaryManager {

    private const val BIN_DIR = "bin"

    fun getBinDir(
        context: Context
    ): File {

        val dir =
            File(
                context.filesDir,
                BIN_DIR
            )

        if (!dir.exists()) {
            dir.mkdirs()
        }

        return dir
    }

    fun getYtDlpFile(
        context: Context
    ): File {

        return File(
            getBinDir(context),
            "yt-dlp"
        )
    }

    fun isYtDlpInstalled(
        context: Context
    ): Boolean {

        return getYtDlpFile(context)
            .exists()
    }
}