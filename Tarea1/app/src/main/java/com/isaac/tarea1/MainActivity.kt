package com.isaac.tarea1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Cargar el fragmento de Acceso por defecto al iniciar el sistema
        replaceFragment(AccesoFragment())

        // Configurar qué pasa cuando tocamos cada botón del menú
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_login -> {
                    replaceFragment(AccesoFragment())
                    true
                }
                R.id.nav_camera -> {
                    replaceFragment(CamaraFragment())
                    true
                }
                R.id.nav_config -> {
                    replaceFragment(ConfigFragment())
                    true
                }
                R.id.nav_records -> {
                    replaceFragment(RegistrosFragment())
                    true
                }
                R.id.nav_info -> {
                    replaceFragment(InfoFragment())
                    true
                }
                else -> false
            }
        }
    }

    // Esta es la función clave que intercambia los fragments en el contenedor negro
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}