package com.example.transaccionesdinamicas

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Ejercicio1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio1)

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
