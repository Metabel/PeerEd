package com.met.peered.models

import kotlinx.serialization.Serializable

@Serializable
data class Session(
    val id: String,
    val tutor_id: String,
    val student_id: String? = null,
    val subject: String,
    val title: String? = null,
    val description: String? = null,
    val start_time: String,  // ISO 8601
    val end_time: String,    // ISO 8601
    val status: String = "scheduled",
    val created_by: String
)