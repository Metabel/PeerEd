package com.met.peered.models

import kotlinx.serialization.Serializable


@Serializable
data class Profile(
    val id: String,
    val email: String,
    val fullname: String? = null,
    val role: String? = null,         // "student" or "tutor"
    val subjects: List<String>? = null,
    val avatar_url: String? = null
)
