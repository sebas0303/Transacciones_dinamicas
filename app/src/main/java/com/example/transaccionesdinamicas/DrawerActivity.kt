package com.example.transaccionesdinamicas

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class DrawerActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_drawer)

        val mainContent = findViewById<View>(R.id.mainContentDrawer)
        ViewCompat.setOnApplyWindowInsetsListener(mainContent) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarDrawer)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawerLayout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        // 1. Sincronizar el botón hamburguesa (☰) con el DrawerLayout
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            android.R.string.ok,
            android.R.string.cancel
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // 2. Fragmento inicial por defecto
        if (savedInstanceState == null) {
            toolbar.title = "Panel Principal"
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.contenedorDrawer,
                    PaginaInfoFragment.newInstance(
                        "Panel Principal",
                        "Bienvenido al sistema con Navigation Drawer."
                    )
                )
                .commit()
        }

        // 3. Escuchar clics en las opciones del menú lateral
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_inicio -> {
                    toolbar.title = "Panel Principal"
                    supportFragmentManager.beginTransaction()
                        .replace(
                            R.id.contenedorDrawer,
                            PaginaInfoFragment.newInstance(
                                "Panel Principal",
                                "Vista principal cargada desde el menú."
                            )
                        )
                        .commit()
                }
                R.id.nav_ajustes -> {
                    toolbar.title = "Configuración"
                    supportFragmentManager.beginTransaction()
                        .replace(
                            R.id.contenedorDrawer,
                            PaginaInfoFragment.newInstance(
                                "Configuración",
                                "Opciones del sistema cargadas dinámicamente."
                            )
                        )
                        .commit()
                }
            }
            // Cerrar el menú lateral tras elegir opción
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // 4. Interceptar el botón Atrás para cerrar el Drawer si está desplegado
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }
}
