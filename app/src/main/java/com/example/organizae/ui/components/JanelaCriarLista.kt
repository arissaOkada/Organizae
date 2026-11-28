package com.example.organizae.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// VERSÃO PROVISÓRIA (Etapa 1). Na Etapa 3 ganha o campo de texto de verdade
// Não é um AlertDialog. A "janela flutuante" é criada pela navegação!!!!
// aqui fica só o conteúdo dela (um Surface com os elementos)

@Composable
fun JanelaCriarLista(

    // Avisa que confirmou, mandando o nome digitado
    onConfirmar: (String) -> Unit,

    // Avisa que cancelou
    onCancelar: () -> Unit
) {
    // Surface - o cartão de fundo da janela, com os cantos arredondados do tema
    Surface(shape = MaterialTheme.shapes.large) {

        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text("Janela 1 — Criar lista")

            Row {
                // Botão Cancelar - só avisa que cancelou
                TextButton(onClick = onCancelar) {
                    Text("Cancelar")
                }

                // Botão Confirmar -  por enquanto manda um nome fixo, já que ainda não tem campo de texto
                TextButton(onClick = { onConfirmar("Lista de teste") }) {
                    Text("Confirmar")
                }
            }
        }
    }
}