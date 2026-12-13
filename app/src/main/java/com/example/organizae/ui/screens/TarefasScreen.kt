package com.example.organizae.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// VERSÃO PROVISORIA (Etapa 1). A Pessoa B faz a tela de verdade na Etapa 4
// Os parâmetros abaixo já são os combinados no guia (só falta o ViewModel, que entra depois)


@Composable
fun TarefasScreen(
    // O id da lista que foi aberta, ele chega pela chave Tarefas(listaId)
    listaId: Int,

    // Avisa que o usuário quer voltar pra Tela 2
    onVoltar: () -> Unit,

    // Avisa que quer escolher a data de uma tarefa NOVA (abre o calendário sem tarefaId)
    onEscolherDataNova: () -> Unit,

    // Avisa que quer mudar a data de uma tarefa que já existe (abre o calendário com o tarefaId)
    onEditarData: (Int) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Mostra o nome da tela e o id recebido, pra conferir que o argumento chegou certo
        Text("Tela 3 — Tarefas da lista $listaId")

        // Botão de data para tarefa nova
        Button(onClick = onEscolherDataNova) {
            Text("Escolher data (tarefa nova)")
        }

        // Botão que simula tocar na data de uma tarefa existente (id inventado por enquanto)
        Button(onClick = { onEditarData(5) }) {
            Text("Editar data da tarefa 5")
        }

        // Botão de voltar
        Button(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}