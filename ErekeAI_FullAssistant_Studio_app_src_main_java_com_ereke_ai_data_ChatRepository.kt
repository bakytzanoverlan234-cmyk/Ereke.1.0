package com.ereke.ai.data

class ChatRepository {
    private val messages = mutableListOf<Message>()
    fun add(m: Message) { messages.add(m) }
    fun all() = messages.toList()
}
