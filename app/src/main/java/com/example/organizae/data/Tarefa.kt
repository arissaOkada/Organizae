package com.example.organizae.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "tarefas",
    foreignKeys = [
        ForeignKey(
            entity = ListaTarefas::class, // Entidade que possui a chave primária referenciada
            parentColumns = ["id"],// Coluna da tabela listas que será referenciada
            childColumns = ["listaId"], // Coluna da tabela tarefas que fará a ligação
            onDelete = ForeignKey.CASCADE // Cria um índice para facilitar buscas pelo listaId
        )
    ],
    indices = [Index(value = ["listaId"])]
)
data class Tarefa(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val listaId: Int,
    val nome: String,
    val data: Long? = null,
    val concluida: Boolean = false
)