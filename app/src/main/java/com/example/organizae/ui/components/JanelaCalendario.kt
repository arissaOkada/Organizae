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

// VERSÃO PROVISÓRIA (Etapa 1). A Pessoa B coloca o DatePicker de verdade na Etapa 2
// Os parâmetros já são os do guia, então o AppNavigation não vai precisar mudar a chamada

@Composable
fun JanelaCalendario(

    // Data que já vem marcada ao abrir, null = nenhuma
    dataInicial: Long?,

    // Avisa a data escolhida. "Long?" porque pode ser null quando o usuário remove a data
    onConfirmar: (Long?) -> Unit,

    // Avisa que cancelou
    onCancelar: () -> Unit
) {
    // Cartão de fundo da janela
    Surface(shape = MaterialTheme.shapes.large) {

        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Título provisório, mostrando a data inicial recebida pra conferir
            Text("Janela 2 — Calendário (data inicial: $dataInicial)")

            Row {

                // Remover data - confirma com null ("Sem data")
                TextButton(onClick = { onConfirmar(null) }) {
                    Text("Remover data")
                }

                // Cancelar - fecha sem mudar nada
                TextButton(onClick = onCancelar) {
                    Text("Cancelar")
                }
                // OK - por enquanto confirma com a data/hora de agora em milissegundos, só pra testar
                TextButton(onClick = { onConfirmar(System.currentTimeMillis()) }) {
                    Text("OK")
                }
            }
        }
    }
}