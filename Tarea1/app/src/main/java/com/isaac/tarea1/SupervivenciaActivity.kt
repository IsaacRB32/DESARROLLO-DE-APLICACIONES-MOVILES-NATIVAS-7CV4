package com.isaac.tarea1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class SupervivenciaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_supervivencia)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_supervivencia)

        // Cargar el bloc de notas (Candado) por defecto
        replaceFragment(CandadoFragment())

        // Configurar los clics del menú rojo
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_candado -> {
                    replaceFragment(CandadoFragment())
                    true
                }
                R.id.nav_decisiones -> {
                    replaceFragment(AccionFragment())
                    true
                }
                R.id.nav_ruta -> {
                    replaceFragment(RutaFragment())
                    true
                }
                R.id.nav_inventario -> {
                    replaceFragment(InventarioFragment())
                    true
                }
                R.id.nav_peligro -> {
                    replaceFragment(PeligroFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container_supervivencia, fragment)
            .commit()
    }
}