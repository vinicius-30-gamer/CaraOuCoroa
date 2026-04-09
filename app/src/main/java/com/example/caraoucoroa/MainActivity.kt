package com.example.caraoucoroa

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import java.util.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Mapeando os componentes do layout
        val botaoJogar = findViewById<Button>(R.id.buttonJogar)
        val imagemMoeda = findViewById<ImageView>(R.id.imageMoeda)

        botaoJogar.setOnClickListener {
            jogarMoeda(imagemMoeda)
        }
    }

    private fun jogarMoeda(imagem: ImageView) {
        // Gera um número aleatório: 0 ou 1
        val resultado = Random().nextInt(2)

        if (resultado == 0) {
            // Se for 0, definimos como Cara
            imagem.setImageResource(R.drawable.moeda_cara)
        } else {
            // Se for 1, definimos como Coroa
            imagem.setImageResource(R.drawable.moeda_coroa)
        }
    }
}