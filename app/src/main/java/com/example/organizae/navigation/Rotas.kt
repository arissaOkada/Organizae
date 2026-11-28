package com.example.organizae.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


//data class será a chave das telas com detalhes
//@Serializable é uma notação colada na chave para que a pilha seja salva ao girar a tela
//data object será a chave das telas que não mudam de acordo com um determinado valor de parâmetro
//NavKey torna a data class/data object numa chave de navegação que será usada para entrar na pilha


//ARQUIVO DAS CHAVES: cada chave aqui é o "endereço" de um destino do app

//ROTAS
@Serializable
data object Entrada : NavKey

@Serializable data object Principal : NavKey

@Serializable data object CriarLista : NavKey

@Serializable data class Tarefas(val listaId: Int) : NavKey

@Serializable data class ExcluirLista(val listaId: Int) : NavKey

@Serializable data class Calendario(val tarefaId: Int? = null) : NavKey

