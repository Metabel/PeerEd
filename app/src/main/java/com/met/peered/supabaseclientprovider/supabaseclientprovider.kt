package com.met.peered.supabaseclientprovider

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage

object supabaseclientprovider {
    //private const val SUPABASE_URL="https://rnhdeyphostkzqqjjutz.supabase.co"
   // private const val SUPABASE_ANON_KEY="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InJuaGRleXBob3N0a3pxcWpqdXR6Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTYzODgyNzIsImV4cCI6MjA3MTk2NDI3Mn0.K_8LFR3t2wTTbhpgpOFYF3J4BZrokb36w2Em4BbKhC0"

    val client=createSupabaseClient(
        supabaseUrl ="https://rnhdeyphostkzqqjjutz.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InJuaGRleXBob3N0a3pxcWpqdXR6Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTYzODgyNzIsImV4cCI6MjA3MTk2NDI3Mn0.K_8LFR3t2wTTbhpgpOFYF3J4BZrokb36w2Em4BbKhC0"
    ){
        install(Auth)
        install(Postgrest)
        install(Storage)
       install(Realtime)
    }
}

