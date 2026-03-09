package com.isaac.tarea1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast

class InventarioFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_inventario, container, false)
        val listView = view.findViewById<ListView>(R.id.lv_inventario)

        // Los objetos clásicos para sobrevivir en Mount Massive
        val objetos = arrayOf(
            "[ \uD83D\uDD0B ] Batería de Videocámara (x3)",
            "[ \uD83E\uDE79 ] Vendaje Médico (x1)",
            "[ \uD83D\uDCDD ] Documento: Proyecto Walrider",
            "[ \uD83D\uDDDD\uFE0F ] Llave del Pabellón B",
            "[ \uD83D\uDCC2 ] Reporte Psiquiátrico de Trager",
            "[ \uD83D\uDCF7 ] Videocámara (Batería al 15%)"
        )

        // Adaptador para mostrar los datos en la pantalla
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, objetos)
        listView.adapter = adapter

        // Qué pasa al tocar un objeto del inventario
        listView.setOnItemClickListener { parent, _, position, _ ->
            val seleccionado = parent.getItemAtPosition(position).toString()
            Toast.makeText(requireContext(), "Examinando: $seleccionado", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}