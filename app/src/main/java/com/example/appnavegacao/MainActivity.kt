package com.example.appnavegacao

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        nav.setOnItemSelectedListener { item ->

            val fragment = when (item.itemId) {
                R.id.nav_home -> HomeFragment()
                R.id.nav_perfil -> PerfilFragment()
                R.id.nav_config -> ConfigFragment()
                R.id.nav_sobre -> SobreFragment()
                else -> null
            }

            fragment?.let {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, it)
                    .commit()
            }

            true
        }

        nav.selectedItemId = R.id.nav_home
    }
}