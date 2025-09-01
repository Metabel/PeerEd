//package com.met.peered.viewmodel
//
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.met.peered.data.remote.SupabaseClientProvider
//import com.met.peered.data.repo.MessageRepository
//import com.met.peered.model.Message
//import io.github.jan.supabase.realtime.RealtimeChannel
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.launch
//
//class MessageViewModel : ViewModel() {
//
//    private val repo = MessageRepository()
//    private val auth = SupabaseClientProvider.client.gotrue
//
//    private val _messages = MutableStateFlow<List<Message>>(emptyList())
//    val messages: StateFlow<List<Message>> = _messages
//
//    private var channel: RealtimeChannel? = null
//
//    fun load(sessionId: String) {
//        viewModelScope.launch {
//            _messages.value = repo.listMessages(sessionId)
//            subscribe(sessionId)
//        }
//    }
//
//    private fun subscribe(sessionId: String) {
//        viewModelScope.launch {
//            channel?.let { repo.unsubscribe(it) }
//            channel = repo.subscribeSessionMessages(sessionId) { inserted ->
//                _messages.value = _messages.value + inserted
//            }
//        }
//    }
//
//    fun send(sessionId: String, content: String) {
//        val uid = auth.currentUserOrNull()?.id ?: return
//        if (content.isBlank()) return
//        viewModelScope.launch {
//            repo.sendMessage(
//                Message(
//                    session_id = sessionId,
//                    sender_id = uid,
//                    content = content
//                )
//            )
//        }
//    }
//
//    override fun onCleared() {
//        super.onCleared()
//        viewModelScope.launch { channel?.let { repo.unsubscribe(it) } }
//    }
//}
//
//
