package com.example.abvq.ui.profiles

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.abvq.R

data class UserProfile(
    val name: String,
    val email: String,
    val imageResId: Int
)

class SharedProfileViewModel : ViewModel() {
    private val _currentProfile = MutableLiveData(
        UserProfile(
            name = "Alessio Leon Falcones",
            email = "aleonf2@uteq.edu.ec",
            imageResId = R.drawable.user2
        )
    )
    val currentProfile: LiveData<UserProfile> = _currentProfile

    fun setEstudianteProfile() {
        _currentProfile.value = UserProfile(
            name = "Alessio Leon Falcones",
            email = "aleonf2@uteq.edu.ec",
            imageResId = R.drawable.user2
        )
    }

    fun setProfesorProfile() {
        _currentProfile.value = UserProfile(
            name = "Docente no especificado",
            email = "docente@uteq.edu.ec",
            imageResId = R.drawable.user
        )
    }

    fun setExternoProfile() {
        _currentProfile.value = UserProfile(
            name = "Joven(a) no especificado(a)",
            email = "externo@uteq.edu.ec",
            imageResId = R.drawable.user
        )
    }
}
