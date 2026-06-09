package com.th.karaoketv.core

object CommandExecutor {

    fun execute(
        command: List<String>
    ): String {

        val process =
            ProcessBuilder(command)
                .redirectErrorStream(true)
                .start()

        return process
            .inputStream
            .bufferedReader()
            .readText()
    }
}