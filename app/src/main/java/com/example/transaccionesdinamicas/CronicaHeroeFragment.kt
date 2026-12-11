package com.example.transaccionesdinamicas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class CronicaHeroeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_cronica_heroe, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvHeroeConsejo).text = arguments?.getString(ARG_HEROE)
        view.findViewById<TextView>(R.id.tvLinajeConsejo).text = arguments?.getString(ARG_LINAJE)
        view.findViewById<TextView>(R.id.tvMensajeConsejo).text =
            arguments?.getString(ARG_MENSAJE)?.let { "\"$it\"" }
    }

    companion object {
        private const val ARG_HEROE = "arg_heroe"
        private const val ARG_LINAJE = "arg_linaje"
        private const val ARG_MENSAJE = "arg_mensaje"

        fun newInstance(heroe: String, linaje: String, mensaje: String) =
            CronicaHeroeFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_HEROE, heroe)
                    putString(ARG_LINAJE, linaje)
                    putString(ARG_MENSAJE, mensaje)
                }
            }
    }
}
