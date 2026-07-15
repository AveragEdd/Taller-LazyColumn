package com.example.taller_lazycolumn_cards_botones

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taller_lazycolumn_cards_botones.ui.theme.Taller_LazyColumn_Cards_BotonesTheme

// ACTIVIDAD PRINCIPAL — Punto de entrada de la aplicación
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Extiende el contenido hasta los bordes de la pantalla
        setContent {
            // Aplica el tema de la app y muestra la pantalla principal
            Taller_LazyColumn_Cards_BotonesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// PANTALLA RAÍZ — Decide qué pantalla mostrar
@Composable
fun AppScreen(modifier: Modifier = Modifier) {
    // Estado que controla si se muestra la lista o los favoritos
    var showFavorites by remember { mutableStateOf(false) }

    // Lista compartida de favoritos entre ambas pantallas
    val favorites = remember { mutableStateListOf<String>() }

    // Navegación simple: cambia entre pantallas según el estado
    if (showFavorites) {
        FavoritesScreen(
            favorites = favorites,
            onBack = { showFavorites = false } // Regresa a la lista principal
        )
    } else {
        CountryListScreen(
            favorites = favorites,
            onViewFavorites = { showFavorites = true }, // Va a la pantalla de favoritos
            modifier = modifier
        )
    }
}


// PANTALLA PRINCIPAL — Muestra la lista completa de países
@Composable
fun CountryListScreen(
    favorites: MutableList<String>,   // Lista de países marcados como favoritos
    onViewFavorites: () -> Unit,       // Acción para navegar a favoritos
    modifier: Modifier = Modifier
) {
    // Lista fija de países disponibles
    val countries = listOf(
        "Alemania", "Argentina", "Australia", "Bélgica", "Bolivia", "Brasil",
        "Canadá", "Chile", "China", "Colombia", "Corea del Sur", "Costa Rica",
        "Cuba", "Dinamarca", "Ecuador", "Egipto", "El Salvador", "España",
        "Estados Unidos", "Finlandia", "Francia", "Grecia", "Guatemala",
        "Honduras", "India", "Italia", "Japón", "Kenia", "Marruecos", "México",
        "Nicaragua", "Nigeria", "Noruega", "Nueva Zelanda", "Países Bajos",
        "Panamá", "Paraguay", "Perú", "Polonia", "Portugal", "Puerto Rico",
        "Reino Unido", "República Dominicana", "Rusia", "Sudáfrica", "Suecia",
        "Suiza", "Tailandia", "Turquía", "Uruguay", "Venezuela", "Vietnam"
    )


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
    ) {
        // Título de la pantalla
        Text(
            text = "Lista de Países",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        // Botón para navegar a la pantalla de favoritos
        // Muestra la cantidad de favoritos guardados en tiempo real
        Button(
            onClick = onViewFavorites,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Filled.Favorite, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Ver Favoritos (${favorites.size})")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Lista desplazable de países
        // Cada elemento es una tarjeta (CountryCard)
        LazyColumn {
            items(countries) { country ->
                CountryCard(
                    country = country,
                    isFavorite = favorites.contains(country), // Verifica si ya es favorito
                    onFavoriteClick = {
                        // Agrega o quita el país de favoritos según su estado actual
                        if (favorites.contains(country)) {
                            favorites.remove(country)
                        } else {
                            favorites.add(country)
                        }
                    }
                )
            }
        }
    }
}

// TARJETA DE PAÍS — Muestra nombre, botón de detalles y favorito
@Composable
fun CountryCard(
    country: String,           // Nombre del país a mostrar
    isFavorite: Boolean,       // Indica si el país está marcado como favorito
    onFavoriteClick: () -> Unit // Acción al presionar el ícono de favorito
) {
    val context = LocalContext.current

    // Cambia el color de fondo según si el país es favorito o no
    val cardColor = if (isFavorite) Color(0xFFFFF3E0) else MaterialTheme.colorScheme.surface

    // Tarjeta con borde rosado si es favorito, sin borde si no lo es
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        border = if (isFavorite)
            androidx.compose.foundation.BorderStroke(2.dp, Color(0xFFE91E63))
        else null
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Nombre del país
            Text(
                text = country,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF37474F),
                modifier = Modifier.weight(1f) // Ocupa el espacio sobrante de la fila
            )

            // Botón "Detalles": muestra el nombre del país en un Toast
            Button(
                onClick = {
                    Toast.makeText(context, "País: $country", Toast.LENGTH_SHORT).show()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text("Detalles", fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.width(6.dp))

            // Botón de favorito: cambia entre corazón lleno y vacío
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorito",
                    tint = if (isFavorite) Color(0xFFE91E63) else Color.Gray
                )
            }
        }
    }
}

// PANTALLA DE FAVORITOS — Muestra solo los países guardados
@Composable
fun FavoritesScreen(
    favorites: List<String>, // Lista de países marcados como favoritos
    onBack: () -> Unit       // Acción para volver a la pantalla principal
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        // Encabezado con botón de regreso y título
        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF607D8B)),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("← Volver")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "Mis Favoritos",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Contenido: mensaje vacío o lista de favoritos
        if (favorites.isEmpty()) {
            // Mensaje cuando el usuario no ha guardado ningún favorito
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No tienes favoritos aún.\n¡Agrega países desde la lista!",
                    fontSize = 16.sp,
                    color = Color.Gray
                )
            }
        } else {
            // Lista desplazable con los países favoritos guardados
            LazyColumn {
                items(favorites) { country ->
                    // Tarjeta de favorito con ícono de corazón y nombre del país
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                        border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFFE91E63)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Ícono decorativo de corazón
                            Icon(
                                Icons.Filled.Favorite,
                                contentDescription = null,
                                tint = Color(0xFFE91E63)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            // Nombre del país favorito
                            Text(
                                text = country,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF37474F)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    Taller_LazyColumn_Cards_BotonesTheme {
        AppScreen()
    }
}