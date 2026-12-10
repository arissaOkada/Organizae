package com.example.organizae.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.organizae.ui.theme.OrganizaeTheme

// Janela 1: pede o nome da lista nova
// Não é um AlertDialog. A "janela flutuante" é criada pela navegação!!!!
// aqui fica só o conteúdo dela (um Surface com os elementos)

@Composable
fun JanelaCriarLista(

    // Avisa que confirmou, mandando o nome digitado
    onConfirmar: (String) -> Unit,

    // Avisa que cancelou
    onCancelar: () -> Unit,

    // modifier opcional (regra do guia): deixa quem usa ajustar tamanho/espaço de fora
    modifier: Modifier = Modifier
) {
    // Guarda o que está sendo digitado (estado LOCAL da janela, começa vazio)
    // remember = guarda o valor entre um redesenho e outro
    // mutableStateOf = valor que, quando muda, faz a janela redesenhar
    // "by" deixa usar "nome" direto (ler e trocar), sem ".value"
    // Quando a janela fecha, esse estado some junto: por isso o que foi digitado é descartado
    var nome by remember { mutableStateOf("") }

    // Surface - o cartão de fundo da janela, com os cantos arredondados do tema
    Surface(
        shape = MaterialTheme.shapes.large,
        modifier = modifier
    ) {

        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Título da janela, com estilo de título do tema
            Text(
                text = "Criar lista",
                style = MaterialTheme.typography.titleLarge
            )

            // Campo de texto com borda (OutlinedTextField)
            OutlinedTextField(
                // value = o que aparece escrito no campo (vem do estado nome)
                value = nome,
                // onValueChange roda a cada letra digitada; "it" é o texto novo, que vai pro estado
                onValueChange = { nome = it },
                // label = o rótulo que aparece dentro/acima do campo
                label = { Text("Nome da lista") },
                // singleLine = true deixa o campo com uma linha só (Enter não quebra linha)
                singleLine = true,
                // Campo ocupa a largura toda da janela
                modifier = Modifier.fillMaxWidth()
            )

            // Botões lado a lado, alinhados à direita (Arrangement.End), na ordem Cancelar, Confirmar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                // Botão Cancelar - só avisa que cancelou
                TextButton(onClick = onCancelar) {
                    Text("Cancelar")
                }

                // Botão Confirmar - manda o nome digitado, já sem os espaços das pontas (trim)
                TextButton(
                    onClick = { onConfirmar(nome.trim()) },
                    // enabled = só deixa clicar se o nome tiver alguma letra
                    // isNotBlank() = "não está vazio e não é só espaço"
                    enabled = nome.isNotBlank()
                ) {
                    Text("Confirmar")
                }
            }
        }
    }
}

// Pré-visualização da janela no Android Studio, com callbacks vazios
@Preview
@Composable
fun JanelaCriarListaPreview() {
    // Aplica o tema do app
    OrganizaeTheme {
        JanelaCriarLista(
            onConfirmar = {},
            onCancelar = {}
        )
    }
}