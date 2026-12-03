package com.example.fragmentact1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val fragment_icono = supportFragmentManager.findFragmentById(R.id.frgIcono) as IconoFragment
        val fragment_cabecera = supportFragmentManager.findFragmentById(R.id.frgCabeceraDetalle) as CabeceraFragment

        fragment_icono.setOnIconoClick {
            fragment_cabecera.cambiarImagen()
        }

    }
}