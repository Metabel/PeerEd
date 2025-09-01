package com.met.peered.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.met.peered.models.Person
import com.met.peered.supabaseclientprovider.supabaseclientprovider
import com.met.peered.navigation.ROUTE_LOGIN
import com.met.peered.navigation.ROUTE_STUDENT
import com.met.peered.navigation.ROUTE_TUTOR
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AuthViewModel(
    private val navController: NavHostController,
    private val context: Context
) {

    private val supabase = supabaseclientprovider.client

    // -----------------------
    // Signup
    // -----------------------
    fun signup(fullname: String, email: String, pass: String, confirmpass: String, role: String) {
        if (email.isBlank() || pass.isBlank() || confirmpass.isBlank()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_LONG).show()
            return
        }

        if (pass != confirmpass) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            try {
                supabase.auth.signUpWith(Email){
                    this.email=email
                    this.password=pass
                }

                // Insert user into "persons" table
                val person = Person(fullname = fullname, email = email, role = role.lowercase())
                supabase.from("persons").insert(person)

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Signup successful!", Toast.LENGTH_SHORT).show()
                    navController.navigate(ROUTE_LOGIN)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Signup error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    // -----------------------
    // Login with role-based navigation
    // -----------------------
    fun login(email: String, pass: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // Sign in
                supabase.auth.signInWith(Email) {
                    this.email = email
                    this.password = pass
                }

                // Fetch the user directly from "persons" table by email
                val personResponse = supabase
                    .from("persons")
                    .select()
                    .eq("email", email)
                    .execute<Person>()

                val person = personResponse.data?.firstOrNull()

                withContext(Dispatchers.Main) {
                    if (person != null) {
                        Toast.makeText(context, "Successfully logged in", Toast.LENGTH_SHORT).show()

                        when (person.role.lowercase()) {
                            "student" -> navController.navigate(ROUTE_STUDENT) {
                                popUpTo(ROUTE_LOGIN) { inclusive = true }
                            }
                            "tutor" -> navController.navigate(ROUTE_TUTOR) {
                                popUpTo(ROUTE_LOGIN) { inclusive = true }
                            }
                            else -> Toast.makeText(context, "Unknown role. Contact support.", Toast.LENGTH_LONG).show()
                        }
                    } else {
                        Toast.makeText(context, "User not found", Toast.LENGTH_LONG).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error logging in: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // -----------------------
    // Logout
    // -----------------------
    fun logout() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                supabase.auth.signOut()
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Logged out!", Toast.LENGTH_SHORT).show()
                    navController.navigate(ROUTE_LOGIN)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Logout error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
