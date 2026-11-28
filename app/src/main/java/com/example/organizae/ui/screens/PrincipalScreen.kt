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

// VERSÃO PROVISORIA (Etapa 1). Na Etapa 3 vira a tela de verdade
// Por enquanto usa um id inventado só pra testar se a navegação funciona
// Na Etapa 2 vai ganhar mais um parâmetro: o ViewModel.

// A tela recebe 3 callbacks (avisos), e nao recebe a pilha de navegação:
// onAbrirLista(listaId) avisa que quer abrir a lista com aquele id
// onCriarLista() avisa que quer abrir a janela de criar lista
// onExcluirLista(listaId) avisa que quer abrir a janela de excluir aquela lista
@Composable
fun PrincipalScreen(

    onAbrirLista: (Int) -> Unit,
    onCriarLista: () -> Unit,
    onExcluirLista: (Int) -> Unit

) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Tela 2 — Principal")

        // Botão que pede pra abrir a lista de teste
        Button(onClick = { onAbrirLista(1) }) {
            Text("Abrir lista de teste")
        }

        // Botão que pede pra abrir a Janela 1 (criar lista)
        Button(onClick = onCriarLista) {
            Text("Criar lista")
        }

        // Botão que pede pra abrir a Janela 3 (excluir) da lista de teste
        Button(onClick = { onExcluirLista(1) }) {
            Text("Excluir lista de teste")
        }
    }
}