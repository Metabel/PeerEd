package com.met.peered.models


import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Person(
    val id: String?=null,     // Supabase Auth user id (uuid)
    val fullname: String,
    val email: String,
    val role: String,

)
