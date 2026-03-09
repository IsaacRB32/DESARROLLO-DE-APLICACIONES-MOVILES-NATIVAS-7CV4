package com.isaac.tarea1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class LaboratorioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_laboratorio)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_lab)

        // Cargar Mainframe por defecto
        replaceFragment(MainframeFragment())

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_mainframe -> {
                    replaceFragment(MainframeFragment())
                    true
                }
                R.id.nav_override -> {
                    replaceFragment(OverrideFragment())
                    true
                }
                R.id.nav_scanner -> {
                    replaceFragment(ScannerFragment())
                    true
                }
                R.id.nav_logs -> {
                    replaceFragment(LogsFragment())
                    true
                }
                R.id.nav_escape -> {
                    replaceFragment(EscapeFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container_lab, fragment)
            .commit()
    }
}