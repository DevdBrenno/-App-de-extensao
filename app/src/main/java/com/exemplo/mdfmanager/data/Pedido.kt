package com.exemplo.mdfmanager.data

import java.util.UUID

enum class StatusPedido {
    CORTE, PINTURA, ACABAMENTO, PRONTO
}

data class Pedido(
    val id: String = UUID.randomUUID().toString(),
    val cliente: String,
    val descricaoPeca: String,
    val dataEntrega: String,
    val status: StatusPedido = StatusPedido.CORTE
)