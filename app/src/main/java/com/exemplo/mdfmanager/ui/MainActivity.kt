package com.exemplo.mdfmanager.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.exemplo.mdfmanager.ui.screens.PedidoScreen
import com.exemplo.mdfmanager.viewmodel.PedidoViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: PedidoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PedidoScreen(viewModel = viewModel)
        }
    }
}