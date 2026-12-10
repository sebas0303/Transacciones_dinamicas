package com.example.transaccionesdinamicas

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class SwipePagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> PaginaInfoFragment.newInstance("Capítulo I", "Desliza hacia la izquierda para avanzar.")
            1 -> PaginaInfoFragment.newInstance("Capítulo II", "Estás navegando mediante ViewPager2.")
            else -> PaginaInfoFragment.newInstance("Capítulo III", "Fin del recorrido horizontal.")
        }
    }
}
