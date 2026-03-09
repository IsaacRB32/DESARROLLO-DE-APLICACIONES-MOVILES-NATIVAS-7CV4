package com.isaac.tarea1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast

class LogsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_logs, container, false)
        val listView = view.findViewById<ListView>(R.id.lv_logs)

        // Registros clasificados del Motor Morfogénico
        val registros = arrayOf(
            "LOG 001: Inicio de Terapia Morfogénica",
            "LOG 002: Fallo de contención en el Pabellón B",
            "LOG 003: El sujeto Billy Hope muestra progreso",
            "LOG 004: Anomalías en la red electromagnética",
            "LOG 005: El Enjambre ha tomado el control",
            "LOG 006: Protocolo de purga iniciado",
            "LOG 007: [DATOS CORRUPTOS]",
            "LOG 008: Llegada de equipo táctico confirmada"
        )

        // Adaptador con texto blanco para que resalte en el fondo azul oscuro
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, registros)
        listView.adapter = adapter

        // Interactividad al tocar un registro
        listView.setOnItemClickListener { parent, _, position, _ ->
            val seleccionado = parent.getItemAtPosition(position).toString()
            Toast.makeText(requireContext(), "Descargando: $seleccionado", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}