package com.example.organizae.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.organizae.data.AppDatabase
import com.example.organizae.data.ListaTarefas
import com.example.organizae.data.TarefasRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TarefasViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TarefasRepository

    // init roda uma vez, quando o ViewModel nasce
    init {
        // Cria o banco
        val banco = Room.databaseBuilder(
            application,
            AppDatabase::class.java,
            "organizae_database"
        ).build()

        // (Etapa 3, Pessoa B: passa também o banco.tarefaDao())
        repository = TarefasRepository(banco.listaDao())
    }



    // LEITURAS

    // Todas as listas, pra Tela 2 mostrar
    // StateFlow<List<ListaTarefas>> -> fluxo que sempre tem a lista atual guardada
    val listas: StateFlow<List<ListaTarefas>> = repository.listarTodas()
        // stateIn transforma o Flow do banco em StateFlow
        .stateIn(
            // scope = roda dentro do viewModelScope (para sozinho quando o ViewModel morre)
            scope = viewModelScope,
            // WhileSubscribed(5000) = ouve o banco enquanto alguma tela estiver olhando,
            // e espera 5 segundos antes de parar (assim girar a tela não reinicia tudo)
            started = SharingStarted.WhileSubscribed(5000),
            // Valor inicial: lista vazia, até o banco responder
            initialValue = emptyList()
        )

    // Busca uma lista pelo id, pra Tela 3 mostrar o nome no título
    // Só repassa o Flow do repository; "?" porque a lista pode não existir
    fun buscarLista(listaId: Int): Flow<ListaTarefas?> = repository.buscarPorId(listaId)




    // ESCRITAS

    // Cria uma lista nova com o nome recebido (chamada pela Janela 1)
    fun criarLista(nome: String) {
        // trim() tira os espaços das pontas: "  Mercado  " vira "Mercado"
        val nomeLimpo = nome.trim()
        // Se ficou vazio (o usuário só digitou espaços), sai da função sem salvar nada
        if (nomeLimpo.isEmpty()) return
        // launch inicia uma coroutine, porque inserir é suspend (mexe no banco)
        viewModelScope.launch {
            // Cria o objeto só com o nome (o id fica 0 e o banco gera o número certo) e insere
            repository.inserir(ListaTarefas(nome = nomeLimpo))
        }
    }

    // Exclui a lista com aquele id (chamada pela Janela 3)
    fun excluirLista(listaId: Int) {
        // Também roda numa coroutine, porque excluir é suspend
        viewModelScope.launch {
            // Manda o repository apagar a lista
            repository.excluirPorId(listaId)
        }
    }

    // (Etapa 3, Pessoa B: aqui embaixo entram tarefasDaLista, dataNovaTarefa e as funções de tarefas)
}