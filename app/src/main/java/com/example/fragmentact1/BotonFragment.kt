package com.example.fragmentact1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button

/**
 * A simple [Fragment] subclass.
 * Use the [BotonFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class BotonFragment : Fragment() {
    // TODO: Rename and change types of parameters
    var listener: Eventos? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_boton, container, false)
    }

    fun setBotonListener(funcion:()-> Unit){
        listener = object:Eventos{
            override fun onIconoSeleccionado(){}
            override fun onBotonSeleccionado(){
                funcion()
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bot = view.findViewById<Button>(R.id.btnCambiar)

        bot.setOnClickListener {
            listener?.onBotonSeleccionado()
        }

    }

}