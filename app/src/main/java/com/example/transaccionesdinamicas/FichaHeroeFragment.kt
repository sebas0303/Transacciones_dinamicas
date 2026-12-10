package com.example.transaccionesdinamicas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class FichaHeroeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_ficha_heroe, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvNombreHeroe).text = arguments?.getString(ARG_NOMBRE)
        view.findViewById<TextView>(R.id.tvTituloHeroe).text = arguments?.getString(ARG_TITULO)
    }

    companion object {
        private const val ARG_NOMBRE = "nombre"
        private const val ARG_TITULO = "titulo"

        fun newInstance(nombre: String, titulo: String) = FichaHeroeFragment().apply {
            arguments = Bundle().apply {
                putString(ARG_NOMBRE, nombre)
                putString(ARG_TITULO, titulo)
            }
        }
    }
}
