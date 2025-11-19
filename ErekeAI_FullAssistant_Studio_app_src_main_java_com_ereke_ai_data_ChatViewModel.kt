package com.ereke.ai.data

import androidx.lifecycle.ViewModel

class ChatViewModel: ViewModel() {
    private val repo = ChatRepository()
    fun send(text: String) {
        repo.add(Message(id = System.currentTimeMillis().toString(), text = text, isUser = true))
    }
    fun messages() = repo.all()
}
