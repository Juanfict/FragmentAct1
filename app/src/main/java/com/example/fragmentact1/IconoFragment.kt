package com.example.fragmentact1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView

/**
 * A simple [Fragment] subclass.
 * Use the [IconoFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class IconoFragment : Fragment() {

    var listener: Eventos?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_icono, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val icono = view.findViewById<ImageView>(R.id.imgIcono)

        icono.setOnClickListener {
            listener?.onIconoSeleccionado()
        }
    }

    fun setOnIconoClick(iconoClic:()->Unit){
        listener = object: Eventos{
            override fun onBotonSeleccionado(){}
            override fun onIconoSeleccionado(){
                iconoClic()
            }
        }
    }

}