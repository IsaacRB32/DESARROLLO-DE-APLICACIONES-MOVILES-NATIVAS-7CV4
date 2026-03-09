package com.isaac.tarea1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast

class RegistrosFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflar (cargar) el diseño XML
        val view = inflater.inflate(R.layout.fragment_registros, container, false)

        // Vincular el ListView que creamos en el XML
        val listView = view.findViewById<ListView>(R.id.lv_variantes)

        // Crear los datos falsos del manicomio
        val variantes = arrayOf(
            "Sujeto 01: Chris Walker",
            "Sujeto 02: Dr. Richard Trager",
            "Sujeto 03: Los Gemelos",
            "Sujeto 04: El Walrider",
            "Sujeto 05: Padre Martin",
            "Sujeto 06: Eddie Gluskin",
            "Sujeto 07: Frank Manera",
            "Sujeto 08: Waylon Park (Denunciante)"
        )

        // El adaptador es el puente entre nuestros datos y la vista visual de Android
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, variantes)
        listView.adapter = adapter

        // Darle interactividad: ¿Qué pasa cuando tocas un paciente de la lista?
        listView.setOnItemClickListener { parent, _, position, _ ->
            val seleccionado = parent.getItemAtPosition(position).toString()
            Toast.makeText(requireContext(), "Desencriptando expediente de: $seleccionado", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}