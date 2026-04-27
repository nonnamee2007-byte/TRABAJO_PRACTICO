package com.example.trabajo_practico

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)
        val edtCodigo = findViewById<EditText>(R.id.edtcodigo)



        //PROGRAMAR EL EVENTO CLICK
        btnEnviar.setOnClickListener {
            //CAPTURAR EL CONTENIDO DE LA  CDT
            val codigo = edtCodigo.text.toString()
            val intents = Intent(this, codigo::class.java)
            intents.putExtra("codigo", codigo)
            startActivity(intents)





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    }
}