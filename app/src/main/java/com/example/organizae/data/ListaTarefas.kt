package com.example.organizae.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// tableName = "listas" dá o nome da tabela no banco (se não colocar, ele usaria o nome da classe)
@Entity(tableName = "listas")
// data class = classe feita só pra guardar dados; o Kotlin cria sozinho equals, toString e copy
data class ListaTarefas(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nome: String
)