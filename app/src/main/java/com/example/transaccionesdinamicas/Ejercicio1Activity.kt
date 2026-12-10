package com.example.transaccionesdinamicas

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Ejercicio1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio1)

        val root = findViewById<android.view.View>(R.id.mainEjercicio1)
        val initialLeft = root.paddingLeft
        val initialTop = root.paddingTop
        val initialRight = root.paddingRight
        val initialBottom = root.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                initialLeft + systemBars.left,
                initialTop + systemBars.top,
                initialRight + systemBars.right,
                initialBottom + systemBars.bottom
            )
            insets
        }

        // 1. Carga inicial sin addToBackStack para no dejar pantalla vacía al retroceder
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(
                    R.id.contenedorEjercicio1,
                    FichaHeroeFragment.newInstance("Frodo Bolsón", "Portador del Anillo")
                )
                .commit()
        }

        // 2. Navegación dinámica con addToBackStack
        findViewById<Button>(R.id.btnVerHobbit).setOnClickListener {
            cambiarFragmento(FichaHeroeFragment.newInstance("Samsagaz Gamyi", "El Leal"))
        }

        findViewById<Button>(R.id.btnVerMago).setOnClickListener {
            cambiarFragmento(FichaHeroeFragment.newInstance("Gandalf", "El Peregrino Gris"))
        }
    }

    private fun cambiarFragmento(nuevoFragmento: FichaHeroeFragment) {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.contenedorEjercicio1, nuevoFragmento)
            .addToBackStack(null)
            .commit()
    }
}
