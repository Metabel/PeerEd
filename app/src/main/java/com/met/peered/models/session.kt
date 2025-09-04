package com.met.peered.models

import kotlinx.serialization.Serializable

@Serializable
data class Session(
    val id: String? = null,
    val tutor_id: String?,
    val student_id: String?,
    val title: String,
    val description: String,
    val time: String,
    val created_at: String? = null,
    val is_booked: Boolean = false,


)
