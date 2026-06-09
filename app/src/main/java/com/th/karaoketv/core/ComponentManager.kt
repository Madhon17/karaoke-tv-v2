package com.th.karaoketv.core

import android.content.Context

object ComponentManager {

    fun getYtDlpStatus(
        context: Context
    ): ComponentStatus {

        return if (
            BinaryManager
                .isYtDlpInstalled(context)
        ) {

            ComponentStatus.INSTALLED

        } else {

            ComponentStatus.NOT_INSTALLED
        }
    }
}