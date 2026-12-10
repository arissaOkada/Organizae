package com.example.organizae.data

import androidx.room.Database
import androidx.room.RoomDatabase


// Por enquanto só tem listas, mas a Pessoa B acrescenta Tarefa e TarefaDao na Etapa 3


// entities = [...] é a lista de tabelas; "::class" se refere à classe em si, não a um objeto
// version = 1 é a versão da estrutura do banco
@Database(entities = [ListaTarefas::class, Tarefa::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun listaDao(): ListaDao
    abstract fun tarefaDao(): TarefaDao
}