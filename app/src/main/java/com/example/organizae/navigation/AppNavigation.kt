package com.example.organizae.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.scene.DialogSceneStrategy
import androidx.navigation3.ui.NavDisplay
import com.example.organizae.ui.components.JanelaCalendario
import com.example.organizae.ui.components.JanelaCriarLista
import com.example.organizae.ui.components.JanelaExcluirLista
import com.example.organizae.ui.screens.EntradaScreen
import com.example.organizae.ui.screens.PrincipalScreen
import com.example.organizae.ui.screens.TarefasScreen
import com.example.organizae.viewmodel.TarefasViewModel

// AppNavigation é o "mapa" do app: reúne os 6 destinos e decide o que cada callback faz na pilha
// É o unico lugar que mexe na pilha (backStack). As telas e janelas só avisam com callbacks
@Composable
fun AppNavigation() {

    // Cria a pilha de navegação, começando só com a chave Entrada (Tela 1)
    // O último item da pilha é sempre o que aparece na tela
    val backStack = rememberNavBackStack(Entrada)

    // Cria a "estratégia de diálogo", que sabe desenhar destinos como janela flutuante
    // Fica dentro de remember pra não ser recriada toda vez que a tela redesenha
    // "<NavKey>" diz que ela trabalha com as chaves
    val dialogStrategy = remember { DialogSceneStrategy<NavKey>() }

    // Pega o ViewModel UMA vez, aqui fora do NavDisplay, pra ser o MESMO em todos os destinos
    // viewModel() cria na primeira vez e, nas próximas (ex.: girar a tela), devolve o mesmo
    // ": TarefasViewModel" diz qual ViewModel queremos
    val viewModel: TarefasViewModel = viewModel()

    // NavDisplay olha o topo da pilha e mostra o destino certo
    NavDisplay(
        // Qual pilha ele deve olhar
        backStack = backStack,
        // O que fazer quando o usuário aperta o botão voltar do celular: tirar o último da pilha
        onBack = { backStack.removeLastOrNull() },
        // Lista de estratégias de cena; sem o dialogStrategy aqui, as janelas abririam como tela cheia
        sceneStrategies = listOf(dialogStrategy),
        // O catálogo: para cada tipo de chave, qual composable desenhar
        entryProvider = entryProvider {

            // Tela 1 - Èntrada
            // entry<Entrada> = "quando a chave do topo for Entrada, desenhe isso"
            entry<Entrada> {
                // Chama a tela e diz o que o onContinuar faz
                EntradaScreen(
                    onContinuar = {
                        // Primeiro adiciona a Principal (a pilha nunca pode ficar vazia)
                        backStack.add(Principal)
                        //Depois tira a Entrada, assim o voltar na Tela 2 fecha o app
                        backStack.remove(Entrada)
                    }
                )
            }

            // Tela 2 - Principal
            entry<Principal> {
                // Chama a tela e liga cada callback a uma ação na pilha
                PrincipalScreen(
                    // Entrega o ViewModel compartilhado, pra tela ler as listas dele
                    viewModel = viewModel,
                    // Abrir lista: coloca a chave Tarefas com o id daquela lista
                    // "id ->" dá um nome ao número que a tela mandou
                    onAbrirLista = { id -> backStack.add(Tarefas(id)) },
                    // Criar lista: coloca a chave da Janela 1
                    onCriarLista = { backStack.add(CriarLista) },
                    // Excluir lista: coloca a chave da Janela 3 com o id da lista
                    onExcluirLista = { id -> backStack.add(ExcluirLista(id)) }
                )
            }

            // Tela 3 - de tarefas
            // "chave ->" pega a chave do topo, pra ler o listaId que veio dentro dela
            entry<Tarefas> { chave ->
                // Chama a tela passando o id e os callbacks
                TarefasScreen(
                    // Lê o listaId de dentro da chave Tarefas
                    listaId = chave.listaId,
                    // Voltar: tira a Tela 3 da pilha, voltando pra Tela 2
                    onVoltar = { backStack.removeLastOrNull() },
                    // Data de tarefa nova: abre o calendário sem tarefaId (fica null)
                    onEscolherDataNova = { backStack.add(Calendario()) },
                    // Data de tarefa existente: abre o calendário com o id da tarefa
                    onEditarData = { tarefaId -> backStack.add(Calendario(tarefaId)) }
                )
            }

            // Janela 1 - de criar lista
            // metadata = DialogSceneStrategy.dialog() marca este destino como janela flutuante
            entry<CriarLista>(metadata = DialogSceneStrategy.dialog()) {
                // Desenha o conteúdo da janela
                JanelaCriarLista(
                    // "nome ->" recebe o nome digitado
                    onConfirmar = { nome ->
                        // Manda o ViewModel salvar a lista nova no banco
                        viewModel.criarLista(nome)
                        // Fecha a janela, voltando pra Tela 2
                        backStack.removeLastOrNull()
                    },
                    // Cancelar só fecha a janela
                    onCancelar = { backStack.removeLastOrNull() }
                )
            }

            // Janela 2 - de calendário
            // DialogProperties(usePlatformDefaultWidth = false) deixa a janela mais larga, senão o calendário fica espremido
            entry<Calendario>(
                metadata = DialogSceneStrategy.dialog(
                    DialogProperties(usePlatformDefaultWidth = false)
                )
            ) { chave ->
                // Desenha o conteúdo da janela
                JanelaCalendario(
                    // (Etapa 4: aqui vai a data atual da tarefa, quando chave.tarefaId não for null)
                    dataInicial = null,
                    // "data ->" recebe a data escolhida (ou null)
                    onConfirmar = { data ->
                        // (Etapa 4: se chave.tarefaId for null, grava em dataNovaTarefa;
                        //  se não for, chama viewModel.alterarData(chave.tarefaId, data))
                        // Fecha a janela, voltando pra Tela 3
                        backStack.removeLastOrNull()
                    },
                    // Cancelar só fecha
                    onCancelar = { backStack.removeLastOrNull() }
                )
            }

            // Janela 3 - de excliur lista
            entry<ExcluirLista>(metadata = DialogSceneStrategy.dialog()) { chave ->
                // Desenha o conteúdo da janela
                JanelaExcluirLista(
                    onConfirmar = {
                        // Manda o ViewModel apagar a lista; o id vem de dentro da chave ExcluirLista
                        viewModel.excluirLista(chave.listaId)
                        // Fecha a janela, voltando pra Tela 2
                        backStack.removeLastOrNull()
                    },
                    // Cancelar só fecha
                    onCancelar = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}