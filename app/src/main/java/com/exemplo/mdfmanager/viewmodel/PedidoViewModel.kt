package com.exemplo.mdfmanager.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.exemplo.mdfmanager.data.Pedido
import com.exemplo.mdfmanager.data.StatusPedido

class PedidoViewModel : ViewModel() {
    val listaPedidos = mutableStateListOf<Pedido>()

    init {
        listaPedidos.addAll(
            listOf(
                Pedido(cliente = "Maria Souza", descricaoPeca = "Caixa de Joias MDF", dataEntrega = "30/05", status = StatusPedido.CORTE),
                Pedido(cliente = "Loja Modas", descricaoPeca = "Logotipo em Relevo", dataEntrega = "05/06", status = StatusPedido.PINTURA)
            )
        )
    }

    fun adicionarPedido(cliente: String, descricao: String, entrega: String) {
        if (cliente.isNotBlank() && descricao.isNotBlank()) {
            listaPedidos.add(
                Pedido(cliente = cliente, descricaoPeca = descricao, dataEntrega = entrega)
            )
        }
    }

    fun avancarStatus(pedidoId: String) {
        val index = listaPedidos.indexOfFirst { it.id == pedidoId }
        if (index != -1) {
            val pedidoAtual = listaPedidos[index]
            val proximoStatus = when (pedidoAtual.status) {
                StatusPedido.CORTE -> StatusPedido.PINTURA
                StatusPedido.PINTURA -> StatusPedido.ACABAMENTO
                StatusPedido.ACABAMENTO -> StatusPedido.PRONTO
                StatusPedido.PRONTO -> StatusPedido.PRONTO
            }
            listaPedidos[index] = pedidoAtual.copy(status = proximoStatus)
        }
    }
}