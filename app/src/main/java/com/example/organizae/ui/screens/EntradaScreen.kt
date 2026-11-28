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

// VERSAO PROVISORIA (Etapa 1). A Pessoa B troca o visual na Etapa 2.
// O importante agora é o parâmetro onContinuar, que não muda depois.

// onContinuar é um callback: a tela só "avisa" que o botão foi tocado, quem decide o que fazer é o AppNavigation
@Composable
fun EntradaScreen(onContinuar: () -> Unit) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Texto provisório que mostra em qual tela está
        Text("Tela 1 — Entrada")

        // Botão que ao ser tocado chama o callback onContinuar
        Button(onClick = onContinuar) {

            Text("Continuar")

        }
    }
}