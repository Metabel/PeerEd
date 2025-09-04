package com.met.peered.models

import io.github.jan.supabase.gotrue.admin.AdminUserBuilder

data class UserProfile(
    val fullname: String,
    val email:String,
    val role:String,
)