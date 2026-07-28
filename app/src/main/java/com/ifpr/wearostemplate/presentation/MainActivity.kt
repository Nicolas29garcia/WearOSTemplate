        private fun salvarCorrida(distanciaKm: Double, tempoSegundos: Long) {
            // 1. Pega a instância do Firebase e cria uma referência para "corridas"
            val database = FirebaseDatabase.getInstance()
            val corridasRef = database.getReference("corridas")

            // 2. Gera uma chave (ID) única para esta nova corrida
            val corridaId = corridasRef.push().key

            if (corridaId != null) {
                // 3. Pega a data e hora atual
                val dataAtual = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date())

                // 4. Cria o objeto da sua data class
                val novaCorrida = Corrida(
                    id = corridaId,
                    distancia = distanciaKm,
                    tempo = tempoSegundos,
                    data = dataAtual
                )

                // 5. Salva no banco de dados usando o ID gerado
                corridasRef.child(corridaId).setValue(novaCorrida)
                    .addOnSuccessListener {
                        // Se você quiser garantir que salvou antes de mostrar a mensagem,
                        // pode colocar o Toast de sucesso aqui dentro!
                    }
                    .addOnFailureListener { error ->
                        Toast.makeText(this, "Erro ao salvar: ${error.message}", Toast.LENGTH_SHORT).show()
                    }
            }
        }