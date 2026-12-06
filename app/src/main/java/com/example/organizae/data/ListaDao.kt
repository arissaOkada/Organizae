package com.example.organizae.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// DAO = Data Access Object. É só uma LISTA de operações: a gente escreve O QUE quer,
// e o Room (com o KSP) escreve sozinho o código de COMO fazer.

// @Dao avisa o Room que esta interface é um DAO
// interface = só a "assinatura" das funções, sem corpo; o corpo quem gera é o Room
@Dao
interface ListaDao {

    // ---------------- LEITURAS (retornam Flow, NÃO são suspend) ----------------

    // @Query com o SQL: pega todas as linhas da tabela listas, em ordem de id (a mais antiga primeiro)
    // Retorna Flow<List<ListaTarefas>>: um fluxo com a lista de listas
    // Por ser Flow, sempre que uma lista for criada ou excluída, o fluxo manda a lista nova
    // e a Tela 2 se atualiza sozinha
    @Query("SELECT * FROM listas ORDER BY id")
    fun listarTodas(): Flow<List<ListaTarefas>>

    // Busca UMA lista pelo id; ":listaId" no SQL é trocado pelo valor do parâmetro listaId
    // "ListaTarefas?" com ? porque pode não achar nada (ex.: a lista foi excluída), aí vem null
    // Usada na Tela 3 pra mostrar o nome da lista no título
    @Query("SELECT * FROM listas WHERE id = :listaId")
    fun buscarPorId(listaId: Int): Flow<ListaTarefas?>

    // ---------------- ESCRITAS (são suspend) ----------------

    // @Insert: o Room gera sozinho o "INSERT INTO listas ..."
    // suspend = função que pode demorar (mexe no banco), então roda numa coroutine sem travar a tela
    @Insert
    suspend fun inserir(lista: ListaTarefas)

    // Exclui a lista com aquele id; o SQL é escrito na mão porque só temos o id, não o objeto inteiro
    // (quando a Pessoa B criar a tabela de tarefas, o CASCADE apaga as tarefas da lista junto)
    @Query("DELETE FROM listas WHERE id = :listaId")
    suspend fun excluirPorId(listaId: Int)
}