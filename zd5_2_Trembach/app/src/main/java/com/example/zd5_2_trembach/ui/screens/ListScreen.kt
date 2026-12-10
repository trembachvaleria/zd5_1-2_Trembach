package com.example.zd5_2_trembach.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.zd5_2_trembach.data.StoreRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navController: NavHostController, isDark: Boolean,  onThemeChange: () -> Unit) {
    val stores = StoreRepository.stores

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Продуктовые магазины") },
                    actions = {
                        IconButton(onClick = onThemeChange) {
                            Icon(
                                imageVector = if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode,
                                contentDescription = "Сменить тему"
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar {
                    Text(
                        text = "Выберите магазин для подробностей",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                items(stores) { store ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable {
                                navController.navigate("detail/${store.id}")
                            },
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = store.name, style = MaterialTheme.typography.titleLarge)
                            Text(text = "Адрес: ${store.address}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = "Рейтинг: ${store.rating}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
}