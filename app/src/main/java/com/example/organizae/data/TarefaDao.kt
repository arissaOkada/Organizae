package com.example.organizae.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TarefaDao {

    // Lista as tarefas de uma lista específica, observando alterações automaticamente
    @Query("SELECT * FROM tarefas WHERE listaId = :listaId ORDER BY id")
    fun listarTarefasPorLista(listaId: Int): Flow<List<Tarefa>>

    // Insere uma nova tarefa no banco de dados
    @Insert
    suspend fun inserirTarefa(tarefa: Tarefa)

    // Atualiza os dados de uma tarefa, inclusive o status de conclusão
    @Update
    suspend fun atualizarTarefa(tarefa: Tarefa)

    // Altera somente a data de uma tarefa pelo seu ID
    @Query("UPDATE tarefas SET data = :novaData WHERE id = :tarefaId")
    suspend fun atualizarData(tarefaId: Int, novaData: Long?)

    // Exclui uma tarefa pelo seu ID
    @Query("DELETE FROM tarefas WHERE id = :tarefaId")
    suspend fun excluirTarefa(tarefaId: Int)
}