package com.example.transaccionesdinamicas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val root = findViewById<android.view.View>(R.id.main)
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

        findViewById<Button>(R.id.btnEjercicio1).setOnClickListener {
            startActivity(Intent(this, Ejercicio1Activity::class.java))
        }
        findViewById<Button>(R.id.btnEjercicio2).setOnClickListener {
            startActivity(Intent(this, Ejercicio2Activity::class.java))
        }
        findViewById<Button>(R.id.btnEjercicio3).setOnClickListener {
            startActivity(Intent(this, SwipeActivity::class.java))
        }
        findViewById<Button>(R.id.btnEjercicio4).setOnClickListener {
            startActivity(Intent(this, TabbedActivity::class.java))
        }
        findViewById<Button>(R.id.btnEjercicio5).setOnClickListener {
            startActivity(Intent(this, DrawerActivity::class.java))
        }
        findViewById<Button>(R.id.btnLaboratorio1).setOnClickListener {
            startActivity(Intent(this, ConsejoElrondActivity::class.java))
        }
    }
}
