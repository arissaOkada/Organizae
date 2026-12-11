package com.example.organizae.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.organizae.data.ListaTarefas
import com.example.organizae.ui.theme.OrganizaeTheme

// ListaItem = UM quadrado da Tela 2 (um cartão com o nome da lista e a lixeira)
// É um componente de EXIBIÇÃO: só mostra o que recebe e avisa os toques. Não guarda estado nenhum
// Não conhece o ViewModel nem a pilha: quem decide o que acontece é quem usa (a PrincipalScreen)

@Composable
fun ListaItem(
    // A lista que este quadrado vai mostrar (vem do banco, com id e nome)
    lista: ListaTarefas,
    // Avisa que o usuário tocou no quadrado (quer abrir a lista)
    onAbrir: () -> Unit,
    // Avisa que o usuário tocou na lixeira (quer excluir a lista)
    onExcluir: () -> Unit,
    // modifier opcional (regra do guia): deixa quem usa ajustar tamanho/espaço de fora
    // "= Modifier" é o valor padrão, então quem chama pode nem passar nada
    modifier: Modifier = Modifier
) {
    // Card = cartão com fundo e cantos arredondados do tema
    // onClick deixa o cartão INTEIRO clicável: tocar em qualquer lugar do quadrado abre a lista
    Card(
        onClick = onAbrir,
        // aspectRatio(1f) = altura igual à largura, ou seja, o cartão fica QUADRADO
        // (a largura quem decide é a grade da Tela 2: metade da tela, menos os espaços)
        modifier = modifier.aspectRatio(1f)
    ) {
        // Box deixa posicionar cada elemento num canto do quadrado
        Box(modifier = Modifier.fillMaxSize()) {

            // Nome da lista, no canto de CIMA à ESQUERDA
            Text(
                // O texto vem de dentro do objeto lista
                text = lista.nome,
                // Estilo de título médio do tema (tamanho e peso da fonte)
                style = MaterialTheme.typography.titleMedium,
                // No máximo 3 linhas; se o nome for maior, termina com "..."
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    // align(TopStart) = canto de cima à esquerda do Box
                    .align(Alignment.TopStart)
                    // 16dp de espaço da borda do cartão
                    .padding(16.dp)
            )

            // IconButton = botão redondo que só tem um ícone dentro
            IconButton(
                onClick = onExcluir,
                modifier = Modifier
                    // align(BottomEnd) = canto de baixo à direita do Box
                    .align(Alignment.BottomEnd)
                    // Pequeno espaço da borda
                    .padding(4.dp)
            ) {
                // Ícone de lixeira do Material
                Icon(
                    // Icons.Default.Delete = desenho da lixeira
                    imageVector = Icons.Default.Delete,
                    // Texto lido pelo leitor de tela (acessibilidade); o guia exige
                    contentDescription = "Excluir lista",
                    // Pinta a lixeira com a cor de erro do tema (vermelho), pra indicar ação perigosa
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

// @Preview mostra o componente no painel de pré-visualização do Android Studio, sem rodar o app
// showBackground = true coloca um fundo branco atrás, pra enxergar melhor
// widthDp = 180 simula a largura de meia tela, pra ver o quadrado no tamanho real
@Preview(showBackground = true, widthDp = 180)
@Composable
fun ListaItemPreview() {
    // Aplica o tema do app, pra pré-visualização ter as mesmas cores e fontes
    OrganizaeTheme {
        // Usa uma lista inventada e callbacks vazios ({} não faz nada), só pra ver o visual
        ListaItem(
            lista = ListaTarefas(id = 1, nome = "Lista de Compras"),
            onAbrir = {},
            onExcluir = {}
        )
    }
}