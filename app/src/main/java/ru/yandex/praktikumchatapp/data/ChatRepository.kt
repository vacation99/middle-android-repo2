package ru.yandex.praktikumchatapp.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.retry

class ChatRepository(
    private val api: ChatApi = ChatApi()
) {

    fun getReplyMessage(): Flow<String> {
        var delayTime: Long = 10
        var errorCount = 0
        return api.getReply().retry {
            delay(delayTime)
            errorCount += 1
            if (errorCount >= 2) delayTime *= 2
            true
        }.onEach {
            errorCount = 0
        }
    }
}