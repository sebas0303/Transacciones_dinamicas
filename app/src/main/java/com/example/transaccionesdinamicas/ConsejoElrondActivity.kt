package com.example.transaccionesdinamicas

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ConsejoElrondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_consejo_elrond)

        val root = findViewById<View>(R.id.mainConsejoElrond)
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

        // 1. Carga inicial automática de Gandalf sin addToBackStack para no dejar pantalla vacía al retroceder
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(
                    R.id.contenedorConsejo,
                    CronicaHeroeFragment.newInstance(
                        "Gandalf el Gris",
                        "Istari (Orden de los Magos)",
                        "El Anillo Único debe ser destruido en las grietas del Monte del Destino."
                    )
                )
                .commit()
        }

        // 2. Navegación dinámica entre los tres representantes guardando historial con addToBackStack(null)
        findViewById<Button>(R.id.btnGandalf).setOnClickListener {
            mostrarCronica(
                CronicaHeroeFragment.newInstance(
                    "Gandalf el Gris",
                    "Istari (Orden de los Magos)",
                    "El Anillo Único debe ser destruido en las grietas del Monte del Destino."
                )
            )
        }

        findViewById<Button>(R.id.btnAragorn).setOnClickListener {
            mostrarCronica(
                CronicaHeroeFragment.newInstance(
                    "Aragorn",
                    "Heredero de Isildur",
                    "Si con mi vida o mi muerte puedo protegerte, lo haré. Cuenta con mi espada."
                )
            )
        }

        findViewById<Button>(R.id.btnLegolas).setOnClickListener {
            mostrarCronica(
                CronicaHeroeFragment.newInstance(
                    "Legolas",
                    "Reino del Bosque Negro",
                    "Las sombras crecen en el Este; los elfos marcharán junto a los hombres."
                )
            )
        }
    }

    private fun mostrarCronica(fragmento: CronicaHeroeFragment) {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.contenedorConsejo, fragmento)
            .addToBackStack(null)
            .commit()
    }
}
