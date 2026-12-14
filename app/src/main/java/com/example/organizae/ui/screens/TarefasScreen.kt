package com.example.organizae.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.organizae.ui.components.EstadoVazio
import com.example.organizae.ui.components.TarefaItem
import com.example.organizae.util.formatarData
import com.example.organizae.viewmodel.TarefasViewModel

@Composable
fun TarefasScreen(
    listaId: Int,
    onVoltar: () -> Unit,
    onEscolherDataNova: () -> Unit,
    onEditarData: (Int) -> Unit,
    viewModel: TarefasViewModel = viewModel()
) {
    var nomeTarefa by remember { mutableStateOf("") }

    // Limpa a data ao entrar em uma lista.
    LaunchedEffect(listaId) {
        viewModel.definirDataNovaTarefa(null)
    }

    // Observa as tarefas da lista aberta.
    val tarefasFlow = remember(listaId) {
        viewModel.tarefasDaLista(listaId)
    }

    val tarefas by tarefasFlow.collectAsState()

    // Observa a data escolhida para a nova tarefa.
    val dataSelecionada by viewModel.dataNovaTarefa.collectAsState()

    // Busca a lista aberta no banco, pra mostrar o NOME dela no título
    // remember(listaId) guarda o Flow, pra não criar uma busca nova a cada redesenho
    // collectAsState(initial = null) = enquanto o banco não responde, vale null
    val lista by remember(listaId) {
        viewModel.buscarLista(listaId)
    }.collectAsState(initial = null)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 32.dp,
                bottom = 16.dp
            ),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        // Cabeçalho.
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    viewModel.definirDataNovaTarefa(null)
                    onVoltar()
                }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Voltar",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Text(
                // Nome da lista aberta; "?." porque a lista pode ainda não ter chegado do banco,
                // e o "?: ''" (elvis) mostra um texto vazio nesse instantinho
                text = lista?.nome ?: "",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                // Nome comprido fica numa linha só e termina com "..."
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Campo para digitar uma nova tarefa.
        OutlinedTextField(
            value = nomeTarefa,
            onValueChange = { nomeTarefa = it },
            label = {
                Text("Digite sua tarefa")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedLabelColor = MaterialTheme.colorScheme.primary,
                unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                cursorColor = MaterialTheme.colorScheme.primary
            )
        )

        // Escolha da data da nova tarefa.
        TextButton(
            onClick = onEscolherDataNova,
            colors = ButtonDefaults.textButtonColors(
                contentColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = "Escolher data"
            )

            Text(
                text = if (dataSelecionada == null) {
                    "Escolher data"
                } else {
                    formatarData(dataSelecionada)
                },
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        // Botão Salvar abaixo de tudo e à direita.
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = {
                    if (nomeTarefa.isNotBlank()) {
                        viewModel.adicionarTarefa(listaId, nomeTarefa)
                        nomeTarefa = ""
                    }
                },
                contentPadding = PaddingValues(
                    horizontal = 20.dp,
                    vertical = 6.dp
                ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text("Salvar")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Minhas tarefas",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        // Mostra as tarefas cadastradas ou a mensagem de lista vazia.
        Box(
            modifier = Modifier.weight(1f)
        ) {
            if (tarefas.isEmpty()) {
                EstadoVazio(
                    mensagem = "Nenhuma tarefa cadastrada."
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(
                        items = tarefas,
                        key = { tarefa -> tarefa.id }
                    ) { tarefa ->
                        TarefaItem(
                            tarefa = tarefa,
                            onAlternar = {
                                viewModel.alternarConcluida(it)
                            },
                            onEditarData = onEditarData,
                            onRemover = {
                                viewModel.excluirTarefa(it.id)
                            }
                        )
                    }
                }
            }
        }
    }
}