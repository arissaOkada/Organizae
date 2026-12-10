package com.example.organizae.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.organizae.ui.theme.OrganizaeTheme

// Janela 3: confirma antes de excluir a lista (nunca excluir sem confirmação)
// O componente nao recebe o listaId: quem sabe qual lista excluir é o AppNavigation pela chave

@Composable
fun JanelaExcluirLista(

    // Avisa que o usuário confirmou a exclusão
    onConfirmar: () -> Unit,

    // Avisa que cancelou
    onCancelar: () -> Unit,

    // modifier opcional (regra do guia): deixa quem usa ajustar tamanho/espaço de fora
    modifier: Modifier = Modifier
) {

    // Cartão de fundo da janela com cantos arredondados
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
                text = "Deseja excluir lista?",
                style = MaterialTheme.typography.titleLarge
            )

            // Aviso de que as tarefas vão junto (o CASCADE do banco apaga elas)
            // bodyMedium = estilo de texto comum do tema
            Text(
                text = "As tarefas desta lista também serão apagadas.",
                style = MaterialTheme.typography.bodyMedium
            )

            // Botões lado a lado, alinhados à direita, na ordem Cancelar, Sim
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                // Cancelar só avisa
                TextButton(onClick = onCancelar) {
                    Text("Cancelar")
                }

                // Sim avisa que confirmou
                TextButton(
                    onClick = onConfirmar,
                    // textButtonColors troca a cor do texto do botão
                    // contentColor = cor de erro do tema (vermelho), pra mostrar que é uma ação perigosa
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Sim")
                }
            }
        }
    }
}

// Pré-visualização da janela no Android Studio, com callbacks vazios
@Preview
@Composable
fun JanelaExcluirListaPreview() {
    // Aplica o tema do app
    OrganizaeTheme {
        JanelaExcluirLista(
            onConfirmar = {},
            onCancelar = {}
        )
    }
}