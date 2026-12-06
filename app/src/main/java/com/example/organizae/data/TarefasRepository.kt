package com.example.organizae.data

import kotlinx.coroutines.flow.Flow


// O REPOSITORY fica entre o ViewModel e os DAOs: o ViewModel pede os dados pra ele,
// e ele busca no lugar certo (aqui, sempre no banco, pelos DAOs).
// É um só pro app inteiro. A Pessoa A cria com as listas; a B acrescenta tarefas na Etapa 3.


// "(private val listaDao: ListaDao)" = o repository RECEBE o DAO pelo construtor (quem cria e entrega é o ViewModel)
// "private val" já guarda o DAO dentro do repository, e private faz só ele enxergar
// (Etapa 3, Pessoa B: acrescenta aqui um segundo parâmetro, ", private val tarefaDao: TarefaDao")
class TarefasRepository(private val listaDao: ListaDao) {

    // LISTAS

    // Todas as listas, em fluxo; só repassa o que o DAO devolve
    fun listarTodas(): Flow<List<ListaTarefas>> = listaDao.listarTodas()

    // Uma lista pelo id, em fluxo; "?" porque pode não existir
    fun buscarPorId(listaId: Int): Flow<ListaTarefas?> = listaDao.buscarPorId(listaId)

    // Insere uma lista; é suspend porque o DAO também é (mexe no banco)
    suspend fun inserir(lista: ListaTarefas) = listaDao.inserir(lista)

    // Exclui a lista com aquele id; também suspend
    suspend fun excluirPorId(listaId: Int) = listaDao.excluirPorId(listaId)

    // (Etapa 3, Pessoa B: aqui embaixo entram as funções de tarefas, repassando pro tarefaDao)
}