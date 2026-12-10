package com.example.transaccionesdinamicas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class PaginaInfoFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_pagina_info, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvTituloPagina).text = arguments?.getString("titulo")
        view.findViewById<TextView>(R.id.tvDescripcionPagina).text = arguments?.getString("desc")
    }

    companion object {
        fun newInstance(titulo: String, desc: String) = PaginaInfoFragment().apply {
            arguments = Bundle().apply {
                putString("titulo", titulo)
                putString("desc", desc)
            }
        }
    }
}
