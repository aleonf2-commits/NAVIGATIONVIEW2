package com.example.abvq.ui.profiles

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.abvq.R
import com.google.android.material.button.MaterialButton

class ProfilesFragment : Fragment(R.layout.fragment_profiles) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val viewModel = ViewModelProvider(requireActivity())[SharedProfileViewModel::class.java]

        val btnExterno = view.findViewById<MaterialButton>(R.id.btn_perfil_externo)
        val btnEstudiante = view.findViewById<MaterialButton>(R.id.btn_perfil_estudiante)
        val btnProfesor = view.findViewById<MaterialButton>(R.id.btn_perfil_profesor)
        val btnVolver = view.findViewById<MaterialButton>(R.id.btn_volver_menu)

        btnExterno.setOnClickListener {
            viewModel.setExternoProfile()
            Toast.makeText(requireContext(), "Perfil seleccionado: Persona No UTEQ (Externo)", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.nav_home)
        }

        btnEstudiante.setOnClickListener {
            viewModel.setEstudianteProfile()
            Toast.makeText(requireContext(), "Perfil seleccionado: Estudiante UTEQ", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.nav_home)
        }

        btnProfesor.setOnClickListener {
            viewModel.setProfesorProfile()
            Toast.makeText(requireContext(), "Perfil seleccionado: Profesor UTEQ", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.nav_home)
        }

        btnVolver.setOnClickListener {
            findNavController().navigate(R.id.nav_home)
        }
    }
}
