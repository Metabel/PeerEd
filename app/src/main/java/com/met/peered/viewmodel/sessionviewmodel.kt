//package com.met.peered.viewmodel
//
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.met.peered.model.Session
//import com.met.peered.models.Session
//import io.github.jan.supabase.SupabaseClient
//import io.github.jan.supabase.SupabaseClientBuilder
//import io.supabase.SupabaseClient
//import io.supabase.SupabaseClientBuilder
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.launch
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//
//class SessionViewModel : ViewModel() {
//
//    private val supabase: SupabaseClient = SupabaseClientBuilder()
//        .url("https://your-project.supabase.co")
//        .apiKey("your-anon-or-service-key")
//        .build()
//
//    private val _sessions = MutableStateFlow<List<Session>>(emptyList())
//    val sessions: StateFlow<List<Session>> = _sessions
//
//    fun loadSessionsForUser(role: String, name: String) {
//        viewModelScope.launch {
//            val result = withContext(Dispatchers.IO) {
//                when (role) {
//                    "tutor" -> supabase.from("sessions").select().eq("tutorName", name).execute()
//                    "student" -> supabase.from("sessions").select().eq("studentName", name).execute()
//                    else -> supabase.from("sessions").select().execute()
//                }
//            }
//            _sessions.value = result.decodeList(Session::class)
//        }
//    }
//
//    fun addSession(session: Session) {
//        viewModelScope.launch {
//            withContext(Dispatchers.IO) {
//                supabase.from("sessions").insert(session).execute()
//            }
//            loadSessionsForUser("tutor", session.tutorName) // or student if needed
//        }
//    }
//
//    fun updateSession(session: Session) {
//        viewModelScope.launch {
//            withContext(Dispatchers.IO) {
//                supabase.from("sessions").update(session).eq("id", session.id).execute()
//            }
//            loadSessionsForUser("tutor", session.tutorName)
//        }
//    }
//
//    fun deleteSession(id: String, role: String, name: String) {
//        viewModelScope.launch {
//            withContext(Dispatchers.IO) {
//                supabase.from("sessions").delete().eq("id", id).execute()
//            }
//            loadSessionsForUser(role, name)
//        }
//    }
//}
