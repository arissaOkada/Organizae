package com.example.organizae.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// ENTIDADE = TABELA. Cada objeto ListaTarefas vira uma LINHA da tabela "listas".

// @Entity diz ao Room: "crie uma tabela a partir desta classe"
// tableName = "listas" dá o nome da tabela no banco (se não colocar, ele usaria o nome da classe)
@Entity(tableName = "listas")
// data class = classe feita só pra guardar dados; o Kotlin cria sozinho equals, toString e copy
data class ListaTarefas(
    // @PrimaryKey marca o id como chave primária (o "RG" de cada linha, que nunca se repete)
    // autoGenerate = true faz o BANCO escolher o número (1, 2, 3...) sozinho
    // "= 0" é o valor padrão: ao criar uma lista nova a gente não passa id, o Room troca o 0 pelo número certo
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    // Coluna com o nome da lista; String sem "?" = obrigatório, nunca null
    val nome: String
)