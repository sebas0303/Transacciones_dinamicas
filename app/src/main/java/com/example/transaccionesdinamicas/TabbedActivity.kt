package com.example.transaccionesdinamicas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class TabbedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tabs)

        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        val viewPager = findViewById<ViewPager2>(R.id.viewPagerTabs)

        // 1. Primero se asigna el adaptador
        viewPager.adapter = SwipePagerAdapter(this)

        // 2. Después se vincula con TabLayoutMediator y se invoca .attach()
        val titulosPestanas = listOf("Inicio", "Exploración", "Resumen")
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = titulosPestanas[position]
        }.attach()
    }
}
