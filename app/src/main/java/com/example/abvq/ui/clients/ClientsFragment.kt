package com.example.abvq.ui.clients

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.abvq.R
import com.google.android.material.button.MaterialButton

class ClientsFragment : Fragment(R.layout.fragment_clients) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnDetalle = view.findViewById<MaterialButton>(R.id.btn_detalle)
        val btnVolverMenu = view.findViewById<MaterialButton>(R.id.btn_volver_menu)

        btnDetalle.setOnClickListener {
            // Acción para ver detalles
        }

        btnVolverMenu.setOnClickListener {
            // Volver al menú principal (Inicio)
            findNavController().navigate(R.id.nav_home)
        }
    }
}
