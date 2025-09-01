//package com.met.peered.viewmodel
//
//import android.net.Uri
//import android.content.ContentResolver
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.met.peered.data.repo.ProfileRepository
//import com.met.peered.data.remote.SupabaseClientProvider
//import com.met.peered.model.Profile
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.launch
//
//class ProfileViewModel : ViewModel() {
//
//    private val repo = ProfileRepository()
//    private val auth = SupabaseClientProvider.client.gotrue
//
//    private val _profile = MutableStateFlow<Profile?>(null)
//    val profile: StateFlow<Profile?> = _profile
//
//    fun load() {
//        val uid = auth.currentUserOrNull()?.id ?: return
//        viewModelScope.launch {
//            _profile.value = repo.getMyProfile(uid)
//        }
//    }
//
//    fun save(fullname: String?, role: String?, subjects: List<String>?) {
//        val uid = auth.currentUserOrNull()?.id ?: return
//        val email = auth.currentUserOrNull()?.email ?: return
//        val existing = _profile.value
//
//        val p = Profile(
//            id = uid,
//            email = email,
//            fullname = fullname ?: existing?.fullname,
//            role = role ?: existing?.role,
//            subjects = subjects ?: existing?.subjects,
//            avatar_url = existing?.avatar_url
//        )
//        viewModelScope.launch {
//            _profile.value = repo.upsertProfile(p)
//        }
//    }
//
//    fun uploadAvatar(contentResolver: ContentResolver, uri: Uri) {
//        val uid = auth.currentUserOrNull()?.id ?: return
//        viewModelScope.launch {
//            val bytes = contentResolver.openInputStream(uri)?.use { it.readBytes() } ?: return@launch
//            val path = "$uid/${System.currentTimeMillis()}.jpg"
//            val url = repo.uploadAvatar(bytes, path)
//            val updated = _profile.value?.copy(avatar_url = url)
//            if (updated != null) {
//                _profile.value = repo.upsertProfile(updated)
//            }
//        }
//    }
//}
//
