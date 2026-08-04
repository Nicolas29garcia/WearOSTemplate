package com.ifpr.wearostemplate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.database.FirebaseDatabase

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Mapeia os elementos do XML
        val btnPlay = findViewById<Button>(R.id.btnPlay)
        val btnStop = findViewById<Button>(R.id.btnStop)
        val btnPerfil = findViewById<Button>(R.id.btnPerfil)

        // 2. Ação do Botão Perfil
        btnPerfil.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }

        // 3. Ação do Botão Play
        btnPlay.setOnClickListener {
            Toast.makeText(this, "Corrida iniciada!", Toast.LENGTH_SHORT).show()
        }

        // 4. Ação do Botão Stop (Salva a corrida no Firebase)
        btnStop.setOnClickListener {
            // Substitua os valores abaixo pelas variáveis reais do seu treino
            salvarCorrida(distanciaKm = 3.5, tempoSegundos = 1200L)
        }
    }

    private fun salvarCorrida(distanciaKm: Double, tempoSegundos: Long) {
        val database = FirebaseDatabase.getInstance()
        val corridasRef = database.getReference("corridas")

        val novaCorridaRef = corridasRef.push()
        val corridaId = novaCorridaRef.key ?: return

        val novaCorrida = Corrida(
            id = corridaId,
            distancia = distanciaKm,
            tempo = tempoSegundos,
            timestamp = System.currentTimeMillis()
        )

        novaCorridaRef.setValue(novaCorrida)
            .addOnSuccessListener {
                Toast.makeText(this, "Corrida salva no Firebase!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { error ->
                Toast.makeText(this, "Erro ao salvar: ${error.message}", Toast.LENGTH_LONG).show()
            }
    }
}