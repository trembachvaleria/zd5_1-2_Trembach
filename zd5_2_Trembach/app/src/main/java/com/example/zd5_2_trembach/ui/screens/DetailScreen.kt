package com.example.zd5_2_trembach.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.zd5_2_trembach.data.StoreRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(id: Int, navController: NavHostController) {
    val context = LocalContext.current
    val store = StoreRepository.stores.find { it.id == id } ?: StoreRepository.stores.first()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("О магазине") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = store.name, style = MaterialTheme.typography.headlineMedium)
            Text(text = "Адрес: ${store.address}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Часы работы: ${store.workingHours}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Рейтинг: ${store.rating}", style = MaterialTheme.typography.bodyLarge)
            Text(text = store.description, style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${store.phone}")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Phone, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Позвонить в магазин")
            }
        }
    }
}