package com.met.peered.models

import kotlinx.serialization.Serializable

@Serializable
data class Message(
    val id: Long? = null,
    val session_id: String,
    val sender_id: String,
    val content: String,
    val created_at: String? = null
)