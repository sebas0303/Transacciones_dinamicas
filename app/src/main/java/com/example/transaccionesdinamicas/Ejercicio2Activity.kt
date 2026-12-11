package com.example.transaccionesdinamicas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Ejercicio2Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio2)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(
                    R.id.contenedorEjercicio2,
                    PaginaInfoFragment.newInstance(
                        "Fragmento Reutilizable",
                        "PaginaInfoFragment renderiza su título y descripción recibidos mediante Bundle."
                    )
                )
                .commit()
        }
    }
}
