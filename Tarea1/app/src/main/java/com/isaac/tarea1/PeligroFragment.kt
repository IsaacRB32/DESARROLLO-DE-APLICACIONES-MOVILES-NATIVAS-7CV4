package com.isaac.tarea1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button

class PeligroFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflamos la vista
        val view = inflater.inflate(R.layout.fragment_peligro, container, false)

        // Buscamos el botón verde del elevador
        val btnBajar = view.findViewById<Button>(R.id.btn_bajar_lab)

        // Le decimos qué hacer al presionarlo
        btnBajar.setOnClickListener {
            // Viajamos a la Activity 3
            val intent = android.content.Intent(requireActivity(), LaboratorioActivity::class.java)
            startActivity(intent)
        }

        return view
    }
}