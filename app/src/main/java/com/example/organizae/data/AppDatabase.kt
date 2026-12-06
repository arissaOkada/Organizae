package com.example.organizae.data

import androidx.room.Database
import androidx.room.RoomDatabase


// O BANCO: junta as entidades (tabelas) e os DAOs (operações) num lugar só.
// Por enquanto só tem listas; a Pessoa B acrescenta Tarefa e TarefaDao na Etapa 3.
// Quem CRIA o banco de fato é o TarefasViewModel (com Room.databaseBuilder); aqui fica só a "planta" dele


// @Database diz ao Room: "esta classe é o banco"
// entities = [...] é a lista de tabelas; "::class" se refere à classe em si, não a um objeto
// version = 1 é a versão da estrutura do banco
// exportSchema = false desliga um arquivo de histórico do banco que não usamos (evita um aviso)
@Database(entities = [ListaTarefas::class], version = 1, exportSchema = false)


// abstract = classe "incompleta": o Room completa ela sozinho (gera o código pelo KSP)
// ": RoomDatabase()" faz o nosso banco herdar tudo que um banco do Room já sabe fazer
abstract class AppDatabase : RoomDatabase() {

    // Uma função abstrata por DAO: a gente só declara, o Room escreve o corpo
    // É por ela que o ViewModel pega o ListaDao
    abstract fun listaDao(): ListaDao
}