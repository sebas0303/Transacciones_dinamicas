package com.example.transaccionesdinamicas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class SwipeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_swipe)

        val viewPager = findViewById<ViewPager2>(R.id.viewPagerSwipe)
        viewPager.adapter = SwipePagerAdapter(this)
    }
}
