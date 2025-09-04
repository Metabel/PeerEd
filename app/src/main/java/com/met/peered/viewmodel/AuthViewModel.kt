package com.met.peered.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.met.peered.models.Person
import com.met.peered.models.UserProfile
import com.met.peered.navigation.ROUTE_HOME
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

     val supabase = supabaseclientprovider.client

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
                supabase.auth.signUpWith(Email) {
                    this.email = email
                    this.password = pass
                }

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

    //login
    fun login(email: String, pass: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // ✅ Sign in
                val result = supabase.auth.signInWith(Email) {
                    this.email = email
                    this.password = pass
                }

                // ✅ Fetch user role by email from person table
                val person = supabase
                    .from("persons")
                    .select {
                        filter {
                            eq("email", email,)   // use email to match
                        }
                    }
                    .decodeSingle<Person>()
                val role = person.role.lowercase()

                // val role = roleResponse["role"] as? String

                CoroutineScope(Dispatchers.Main).launch {
                    Toast.makeText(context, "Successfully logged in", Toast.LENGTH_SHORT).show()
                    when (role?.lowercase()) {
                        "tutor" -> navController.navigate(ROUTE_TUTOR)
                        "student" -> navController.navigate(ROUTE_STUDENT)
                        else -> navController.navigate(ROUTE_HOME) // fallback
                    }
                }

            } catch (e: Exception) {
                CoroutineScope(Dispatchers.Main).launch {
                    Toast.makeText(context, "Error logging in: ${e.message}", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }

    fun fetchUserProfile(email: String, onResult: (UserProfile?) -> Unit) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // Fetch the user's profile from the 'persons' table using their email.
                val person = supabase
                    .from("persons")
                    .select {
                        filter {
                            eq("email", email)
                        }
                    }
                    .decodeSingle<Person>()

                // Create a UserProfile object from the fetched data.
                val userProfile = UserProfile(
                    fullname = person.fullname,
                    email = person.email,
                    role = person.role
                )

                // Return the UserProfile object via the callback.
                withContext(Dispatchers.Main) {
                    onResult(userProfile)
                }
            } catch (e: Exception) {
                // If an error occurs, print the stack trace and return null via the callback.
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    onResult(null)
                    Toast.makeText(context, "Error fetching profile: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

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







