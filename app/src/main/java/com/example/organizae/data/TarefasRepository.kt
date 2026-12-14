package com.example.organizae.data

import kotlinx.coroutines.flow.Flow


// (Etapa 3, Pessoa B: acrescenta aqui um segundo parâmetro,", private val tarefaDao: TarefaDao")
class TarefasRepository(private val listaDao: ListaDao,
                        private val tarefaDao: TarefaDao) {

    // LISTAS

    // Todas as listas em fluxo, só repassa o que o dao devolve
    fun listarTodas(): Flow<List<ListaTarefas>> = listaDao.listarTodas()

    // Uma lista pelo id, em fluxo. "?" porque pode não existir
    fun buscarPorId(listaId: Int): Flow<ListaTarefas?> = listaDao.buscarPorId(listaId)

    // Insere uma lista, é suspend porque o dao também é (mexe no banco)
    suspend fun inserir(lista: ListaTarefas) = listaDao.inserir(lista)

    // Exclui a lista com aquele id, também suspend
    suspend fun excluirPorId(listaId: Int) = listaDao.excluirPorId(listaId)

    // (Etapa 3, Pessoa B: aqui embaixo entram as funções de tarefas, repassando pro tarefaDao)

    // TAREFAS

    // Lista as tarefas de uma lista específica, em fluxo
    fun listarTarefasPorLista(listaId: Int): Flow<List<Tarefa>> =
        tarefaDao.listarTarefasPorLista(listaId)

    // Uma tarefa pelo id, em fluxo. "?" porque pode não existir
    fun buscarTarefa(tarefaId: Int): Flow<Tarefa?> = tarefaDao.buscarTarefa(tarefaId)

    // Insere uma nova tarefa
    suspend fun inserirTarefa(tarefa: Tarefa) =
        tarefaDao.inserirTarefa(tarefa)

    // Atualiza uma tarefa, incluindo seu status de conclusão
    suspend fun atualizarTarefa(tarefa: Tarefa) =
        tarefaDao.atualizarTarefa(tarefa)

    // Atualiza somente a data de uma tarefa pelo seu ID
    suspend fun atualizarData(tarefaId: Int, novaData: Long?) =
        tarefaDao.atualizarData(tarefaId, novaData)

    // Exclui uma tarefa pelo seu ID
    suspend fun excluirTarefa(tarefaId: Int) =
        tarefaDao.excluirTarefa(tarefaId)
}