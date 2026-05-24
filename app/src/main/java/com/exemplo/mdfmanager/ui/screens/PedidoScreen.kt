package com.exemplo.mdfmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.exemplo.mdfmanager.data.Pedido
import com.exemplo.mdfmanager.data.StatusPedido
import com.exemplo.mdfmanager.viewmodel.PedidoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidoScreen(viewModel: PedidoViewModel) {
    var cliente by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var entrega by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Oficina & Arte MDF - Gestão") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Novo Pedido", style = MaterialTheme.typography.titleMedium)
                    OutlinedTextField(value = cliente, onValueChange = { cliente = it }, label = { Text("Nome do Cliente") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = descricao, onValueChange = { descricao = it }, label = { Text("Descrição da Peça") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = entrega, onValueChange = { entrega = it }, label = { Text("Prazo de Entrega") }, modifier = Modifier.fillMaxWidth())
                    
                    Button(
                        onClick = {
                            viewModel.adicionarPedido(cliente, descricao, entrega)
                            cliente = ""; descricao = ""; entrega = ""
                        },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Salvar na Oficina")
                    }
                }
            }

            Text("Pedidos em Andamento", style = MaterialTheme.typography.titleLarge)

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(viewModel.listaPedidos) { pedido ->
                    CardPedido(pedido = pedido, onAvancarStatus = { viewModel.avancarStatus(pedido.id) })
                }
            }
        }
    }
}

@Composable
fun CardPedido(pedido: Pedido, onAvancarStatus: () -> Unit) {
    val corStatus = when (pedido.status) {
        StatusPedido.CORTE -> Color(0xFFE57373)
        StatusPedido.PINTURA -> Color(0xFFFFB74D)
        StatusPedido.ACABAMENTO -> Color(0xFF64B5F6)
        StatusPedido.PRONTO -> Color(0xFF81C784)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(pedido.cliente, style = MaterialTheme.typography.titleMedium)
                Text("Peça: ${pedido.descricaoPeca}", style = MaterialTheme.typography.bodyMedium)
                Text("Entrega: ${pedido.dataEntrega}", style = MaterialTheme.typography.bodySmall)
                
                Surface(color = corStatus, shape = MaterialTheme.shapes.small, modifier = Modifier.padding(top = 4.dp)) {
                    Text(text = pedido.status.name, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
            }

            if (pedido.status != StatusPedido.PRONTO) {
                Button(onClick = onAvancarStatus) {
                    Text("Avançar")
                }
            }
        }
    }
}