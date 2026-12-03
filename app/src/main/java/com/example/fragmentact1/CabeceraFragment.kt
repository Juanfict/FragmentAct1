package com.example.fragmentact1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView


/**
 * A simple [Fragment] subclass.
 * Use the [CabeceraFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CabeceraFragment : Fragment() {
    private lateinit var imagen: ImageView
    private var imagenes: MutableList<Int>?=null

    private var imagen_curso:Int = 1

    // TODO: Rename and change types of parameters
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_cabecera, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        imagen = view.findViewById<ImageView>(R.id.imageView)
        imagenes = mutableListOf<Int>(R.drawable.montana,R.drawable.lago,R.drawable.ic_launcher_background,R.drawable.ic_launcher_foreground)

    }

    fun cambiarImagen(){

        if(imagen_curso == imagenes?.size)
            imagen_curso = 0

        imagen.setImageResource(imagenes!![imagen_curso++])
    }

}