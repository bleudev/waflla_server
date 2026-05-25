package com.bleudev

import kotlin.coroutines.startCoroutine
import com.bleudev.waflla.server.WafllaServerMain
import com.bleudev.waflla.server.test.WafllaServerTests
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
suspend fun main(args: Array<String>) {
    val test = args.contains("-t")

    withContext(Dispatchers.Default) {
        launch {
            server(args)
        }
        if (test)
            launch {
                test()
            }
    }

    WafllaServerMain.main(args)
}

suspend fun server(args: Array<String>) {
    WafllaServerMain.main(args)
}

suspend fun test() {
    WafllaServerTests.main()
}