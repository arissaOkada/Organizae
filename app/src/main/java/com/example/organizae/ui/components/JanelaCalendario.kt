package com.example.organizae.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.organizae.ui.theme.OrganizaeTheme

// Janela 2: calendário pra escolher, trocar ou remover a data de uma tarefa
// Serve pra tarefa nova e pra tarefa existente; quem decide o que fazer com a data é o AppNavigation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JanelaCalendario(
    // Data que já vem marcada ao abrir, null = nenhuma
    dataInicial: Long?,
    // Avisa a data escolhida. "Long?" porque pode ser null quando o usuário remove a data
    onConfirmar: (Long?) -> Unit,
    onCancelar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val estadoCalendario = rememberDatePickerState(
        initialSelectedDateMillis = dataInicial
    )

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            DatePicker(
                state = estadoCalendario,
                showModeToggle = false
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(
                    onClick = { onConfirmar(null) }
                ) {
                    androidx.compose.material3.Text("Remover data")
                }

                Row {
                    TextButton(
                        onClick = onCancelar
                    ) {
                        androidx.compose.material3.Text("Cancelar")
                    }

                    TextButton(
                        onClick = {
                            onConfirmar(estadoCalendario.selectedDateMillis)
                        }
                    ) {
                        androidx.compose.material3.Text("OK")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun JanelaCalendarioPreview() {
    OrganizaeTheme {
        JanelaCalendario(
            dataInicial = null,
            onConfirmar = {},
            onCancelar = {}
        )
    }
}