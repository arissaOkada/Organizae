package com.example.organizae.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface ListaDao {

    //LEITURAS (retornam Flow, e não são suspend)

    // Retorna Flow<List<ListaTarefas>>: um fluxo com a lista de listas
    @Query("SELECT * FROM listas ORDER BY id")
    fun listarTodas(): Flow<List<ListaTarefas>>

    // Busca uma lista pelo id
    // "ListaTarefas?" com ? porque pode não achar nada
    // Usada na Tela 3 pra mostrar o nome da lista no título
    @Query("SELECT * FROM listas WHERE id = :listaId")
    fun buscarPorId(listaId: Int): Flow<ListaTarefas?>

    // ESCRITAS (são suspend)

    @Insert
    suspend fun inserir(lista: ListaTarefas)

    // Exclui a lista com aquele id
    @Query("DELETE FROM listas WHERE id = :listaId")
    suspend fun excluirPorId(listaId: Int)
}