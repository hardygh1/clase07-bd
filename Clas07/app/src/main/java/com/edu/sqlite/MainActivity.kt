package com.edu.sqlite

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.edu.sqlite.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    //Crear variable  de acceso a la clase
    lateinit var amigosDBHelper: miSQLiteHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // Crear el contexto
        amigosDBHelper = miSQLiteHelper(this)

        //Activar el botón de guardado
        binding.btGuardar.setOnClickListener{
            if (binding.etNombre.text.isNotBlank() && binding.etEmail.text.isNotBlank()){
                amigosDBHelper.anyadirDato(binding.etNombre.text.toString(),
                    binding.etEmail.text.toString())
                binding.etNombre.text.clear()
                binding.etEmail.text.clear()
                //En caso si se haya podido guardar el dato
                Toast.makeText(this, "Guardado",Toast.LENGTH_SHORT).show()
            } else {
                //En caso no se pueda guardar el dato
                Toast.makeText(this, "No se ha podido guardar",Toast.LENGTH_LONG).show()
            }
        }
    }
}