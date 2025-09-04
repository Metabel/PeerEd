package com.met.peered.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.met.peered.models.Session
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
//import io.github.jan.supabase.postgrest.query.filter.eq
import io.github.jan.supabase.realtime.channel
import io.github.jan.supabase.realtime.postgresChangeFlow
import io.github.jan.supabase.realtime.PostgresAction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SessionViewModel(private val client: SupabaseClient) : ViewModel() {

     val _sessions = MutableStateFlow<List<Session>>(emptyList())
    val sessions: StateFlow<List<Session>> get() = _sessions

     var currentTutorId: String? = null

    /**
     * Start listening to real-time changes for a specific tutor's sessions.
     */
//    fun startRealtimeSessionListener(tutorId: String) {
//        currentTutorId = tutorId
//        viewModelScope.launch {
//            // Fetch initial data
//            fetchSessions(tutorId)
//
//            // Start real-time updates
//
//            client.channel("session-realtime")
//                .postgresChangeFlow<PostgresAction>{
//                   schema="public"
//                   table="session"
//                }
//                .collect {
//                    fetchSessions(tutorId)
//                }
//        }
//    }

    /**
     * Fetch all sessions for a specific tutor.
     */
    fun fetchSessions(tutorId: String) {
        viewModelScope.launch {
            try {
                val result = client.from("session")
                    .select(columns = Columns.ALL) {
                        filter { eq("tutor_id", tutorId) }
                    }
                    .decodeList<Session>()

                _sessions.value = result
            } catch (e: Exception) {
                println("Error fetching sessions: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    /**
     * Fetch sessions for all tutors (no filtering).
     */
    fun fetchSessionsForAllTutors() {
        viewModelScope.launch {
            try {
                val result = client.from("session")
                    .select(
                        columns = Columns.list(
                            "id", "tutor_id", "student_id",
                            "title", "description", "time",
                            "created_at", "is_booked"
                        )
                    )
                    .decodeList<Session>()

                _sessions.value = result
            } catch (e: Exception) {
                println("Error fetching all sessions: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    /**
     * Add a new session for a specific tutor.
     */
    fun addSession(session: Session) {
        viewModelScope.launch {
            try {
                client.from("session").insert(session)

                session.tutor_id?.let { tutorId ->
                    fetchSessions(tutorId)
                }
            } catch (e: Exception) {
                println("Error adding session: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    /**
     * Update an existing session.
     */
    fun updateSession(sessionId: String, updatedSession: Session) {
        viewModelScope.launch {
            try {
                client.from("session").update(updatedSession) {
                    filter { eq("id", sessionId) }
                }

                updatedSession.tutor_id?.let { tutorId ->
                    fetchSessions(tutorId)
                }
            } catch (e: Exception) {
                println("Error updating session: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    /**
     * Delete a session.
     */
    fun deleteSession(sessionId: String) {
        viewModelScope.launch {
            try {
                client.from("session").delete {
                    filter { eq("id", sessionId) }
                }

                currentTutorId?.let {
                    fetchSessions(it)
                } ?: fetchSessionsForAllTutors()
            } catch (e: Exception) {
                println("Error deleting session: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    /**
     * Book a session for a student.
     */
    fun bookSession(sessionId: String, studentId: String) {
        viewModelScope.launch {
            try {
                client.from("session").update(
                    mapOf(
                        "student_id" to studentId,
                        "is_booked" to true
                    )
                ) {
                    filter { eq("id", sessionId) }
                }

                // Update the state based on who is viewing the sessions
                currentTutorId?.let { fetchSessions(it) } ?: fetchSessionsForAllTutors()
                println("Session $sessionId successfully booked by student $studentId")
            } catch (e: Exception) {
                println("Error booking session: ${e.message}")
                e.printStackTrace()
            }
        }
    }
}