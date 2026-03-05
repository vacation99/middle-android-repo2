package ru.yandex.praktikumchatapp.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.retry

class ChatRepository(
    private val api: ChatApi = ChatApi()
) {

    private var delayTime: Long = 10
    private var attempt = 0

    fun getReplyMessage(): Flow<String> {
        return api.getReply().retry {
            delay(delayTime)
            attempt += 1
            if (attempt >= 2) delayTime *= 2
            true
        }.onEach {
            attempt = 0
        }
    }
}