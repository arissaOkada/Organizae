package com.example.organizae.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.organizae.ui.components.ListaItem
import com.example.organizae.viewmodel.TarefasViewModel

// Tela 2: mostra todas as listas em quadrados (2 por linha), com título fixo no topo
// e o botão + fixo embaixo, numa faixa própria
// Esta tela NÃO cria nem exclui nada: só avisa (callbacks) e quem decide é o AppNavigation

// A tela recebe 3 callbacks (avisos), e nao recebe a pilha de navegação:
// onAbrirLista(listaId) avisa que quer abrir a lista com aquele id
// onCriarLista() avisa que quer abrir a janela de criar lista
// onExcluirLista(listaId) avisa que quer abrir a janela de excluir aquela lista
@Composable
fun PrincipalScreen(

    // O ViewModel compartilhado, de onde a tela LÊ as listas
    viewModel: TarefasViewModel,
    onAbrirLista: (Int) -> Unit,
    onCriarLista: () -> Unit,
    onExcluirLista: (Int) -> Unit

) {

    // Lê as listas do ViewModel
    // collectAsState transforma o StateFlow num estado do Compose: quando o banco muda, a tela redesenha sozinha
    // "by" deixa usar "listas" direto, sem precisar escrever ".value"
    val listas by viewModel.listas.collectAsState()

    // Scaffold = "esqueleto" padrão de tela do Material: organiza o conteúdo e o rodapé
    Scaffold(
        // bottomBar = a faixa FIXA de baixo da tela (não rola junto com as listas)
        bottomBar = {
            // Coluna com a divisória em cima e o botão embaixo
            Column {
                // Linha divisória que separa as listas do botão
                HorizontalDivider()
                // Box ocupando a largura toda, pra centralizar o botão
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        // navigationBarsPadding = deixa espaço pra barra de navegação do celular (a de baixo)
                        .navigationBarsPadding()
                        // 16dp de espaço em cima e embaixo do botão
                        .padding(vertical = 16.dp),
                    // Coloca o botão no centro
                    contentAlignment = Alignment.Center
                ) {
                    // Botão redondo +; ao tocar, só avisa que quer criar uma lista
                    FloatingActionButton(
                        onClick = onCriarLista,
                        // CircleShape = formato de círculo
                        shape = CircleShape,
                        // Mesma cor escura do botão Continuar da Tela 1, pra combinar
                        containerColor = Color(0xFF242326),
                        // Cor do ícone dentro do botão
                        contentColor = Color.White
                    ) {
                        // Ícone de + dentro do botão, com descrição pra acessibilidade
                        Icon(Icons.Default.Add, contentDescription = "Criar lista")
                    }
                }
            }
        }
    ) { innerPadding ->
        // innerPadding = espaço que o Scaffold reserva (barra de status em cima, e o rodapé com o botão embaixo)
        // Precisa ser aplicado no conteúdo, senão o título fica atrás da barra de status e as listas atrás do botão

        // Coluna com todo o conteúdo da tela
        Column(
            modifier = Modifier
                // Ocupa a tela toda
                .fillMaxSize()
                // Aplica o espaço reservado pelo Scaffold
                .padding(innerPadding)
                // Mais 16dp nas laterais, pra nada ficar colado na borda
                .padding(horizontal = 16.dp)
        ) {

            // Título fixo no topo (fica FORA da grade, então não rola junto)
            // Mesmo estilo do "Organizaê" da Tela 1: fonte serifada e itálica, grande
            Text(
                text = "Bem-vindo",
                // Tamanho da fonte (sp = unidade de texto, que respeita o tamanho de fonte do celular)
                fontSize = 44.sp,
                // FontFamily.Serif = fonte "com pezinho", a mesma da Tela 1
                fontFamily = FontFamily.Serif,
                // Itálico, como na Tela 1
                fontStyle = FontStyle.Italic,
                // Cor do texto do tema (escura no modo claro, clara no modo escuro)
                color = MaterialTheme.colorScheme.onSurface,
                // Espaço em cima (24dp) e embaixo (16dp) do título
                modifier = Modifier.padding(top = 24.dp, bottom = 16.dp)
            )

            // Linha divisória logo abaixo do título (também fixa)
            HorizontalDivider()

            // Se não tem nenhuma lista, mostra a mensagem de vazio; se tem, mostra as listas
            if (listas.isEmpty()) {
                // ⚠ PROVISÓRIO: quando a Pessoa B terminar o EstadoVazio, trocar este Box inteiro por:
                // EstadoVazio(mensagem = "Nenhuma lista ainda. Toque em + para criar.")

                // Box ocupando o resto da tela, com o conteúdo no centro
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    // Mensagem de vazio, com a cor de texto mais apagada do tema
                    Text(
                        text = "Nenhuma lista ainda. Toque em + para criar.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                // LazyVerticalGrid = grade que rola e só desenha os quadrados que aparecem na tela
                LazyVerticalGrid(
                    // GridCells.Fixed(2) = sempre 2 colunas; cada quadrado fica com metade da largura
                    columns = GridCells.Fixed(2),
                    // 16dp de espaço antes da primeira linha e depois da última
                    contentPadding = PaddingValues(vertical = 16.dp),
                    // 16dp de espaço entre os quadrados lado a lado
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    // 16dp de espaço entre uma linha de quadrados e outra
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // items cria um ListaItem pra cada lista
                    // key = { it.id } diz ao Compose qual item é qual (pelo id), assim ao excluir ele não se confunde
                    items(listas, key = { it.id }) { lista ->
                        // Um quadrado da grade
                        ListaItem(
                            // A lista deste quadrado
                            lista = lista,
                            // Tocou no quadrado: avisa o AppNavigation com o id desta lista
                            onAbrir = { onAbrirLista(lista.id) },
                            // Tocou na lixeira: avisa o AppNavigation com o id desta lista
                            onExcluir = { onExcluirLista(lista.id) }
                        )
                    }
                }
            }
        }
    }
}