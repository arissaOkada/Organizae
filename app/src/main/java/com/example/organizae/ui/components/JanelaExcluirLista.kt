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

// ⚠VERSÃO PROVISORIA (Etapa 1). Na Etapa 3 ganha o aviso e o "Sim"
// O componente nao recebe o listaId: quem sabe qual lista excluir é o AppNavigation pela chave

@Composable
fun JanelaExcluirLista(

    // Avisa que o usuário confirmou a exclusão
    onConfirmar: () -> Unit,

    // Avisa que cancelou
    onCancelar: () -> Unit
) {

    // Cartão de fundo da janela com cantos arredondados
    Surface(shape = MaterialTheme.shapes.large) {

        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text("Janela 3 — Deseja excluir lista?")

            Row {
                // Cancelar só avisa
                TextButton(onClick = onCancelar) {
                    Text("Cancelar")
                }

                // Sim avisa que confirmou
                TextButton(onClick = onConfirmar) {
                    Text("Sim")
                }
            }
        }
    }
}