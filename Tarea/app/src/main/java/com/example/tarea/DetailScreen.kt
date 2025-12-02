

package com.example.tarea

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

// ✨ CORRECCIÓN 1: Creamos una data class para organizar los datos de forma clara.
data class DetailItem(val title: String, val imageResId: Int, val description: String)

// --- Base de Datos de Detalles ---
private val detailDatabase = mapOf(
    // ✨ CORRECCIÓN 2: Usamos la nueva data class. Es mucho más legible.
    "coliseo" to DetailItem(
        title = "Coliseo de Roma",
        imageResId = R.drawable.lugar_roma,
        description = "Construido en el siglo I, el Coliseo es el anfiteatro más grande jamás construido. Podía albergar a más de 50,000 espectadores para sus famosos juegos de gladiadores."
    ),
    "venecia" to DetailItem(
        title = "Canales de Venecia",
        imageResId = R.drawable.lugar_venecia,
        description = "La ciudad de Venecia está construida sobre un archipiélago de 118 pequeñas islas unidas por más de 400 puentes. Navegar en góndola es una experiencia única."
    ),
    "florencia" to DetailItem("Catedral de Florencia", R.drawable.lugar_florencia, "La cúpula de la catedral, diseñada por Brunelleschi, es una obra maestra de la ingeniería renacentista y sigue siendo la cúpula de ladrillo más grande del mundo."),
    "milan" to DetailItem("Duomo de Milán", R.drawable.lugar_milan, "Esta impresionante catedral gótica tardó casi seis siglos en completarse. Su tejado ofrece vistas espectaculares de la ciudad y los Alpes en días despejados."),

    // Aquí había nombres de imágenes incorrectos (pizza, pasta, etc.), los he corregido a como los definimos antes.
    "pizza" to DetailItem("Pizza Napolitana", R.drawable.pizza, "La pizza napolitana auténtica está protegida por la UNESCO. Su masa debe ser suave y elástica, y tradicionalmente se hornea en un horno de leña a alta temperatura."),
    "pasta" to DetailItem("Pasta Carbonara", R.drawable.pasta, "La verdadera carbonara no lleva crema. Su cremosidad proviene de una emulsión de yemas de huevo, queso Pecorino Romano, guanciale (papada de cerdo curada) y pimienta negra."),
    "lasagna" to DetailItem("Lasagna alla Bolognese", R.drawable.lasania, "Originaria de la región de Emilia-Romaña, este platillo consiste en capas de pasta intercaladas con ragú (salsa boloñesa), bechamel y queso Parmigiano-Reggiano."),
    "gelato" to DetailItem("Gelato Artesanal", R.drawable.gelato, "A diferencia del helado industrial, el gelato tiene menos grasa y se sirve a una temperatura ligeramente más alta, lo que intensifica su sabor y le da una textura más densa y sedosa."),

    // Lo mismo para los consejos, usando los nombres de imagen correctos.
    "frases" to DetailItem("Aprende Frases Básicas", R.drawable.frase, "Los italianos aprecian enormemente cuando los turistas intentan hablar su idioma. Aprender 'per favore' (por favor), 'grazie' (gracias), 'buongiorno' (buenos días) y 'mi scusi' (disculpe) marcará una gran diferencia."),
    "transporte" to DetailItem("Usa el Transporte Público", R.drawable.transporte, "En ciudades como Roma o Milán, el metro y los autobuses son la forma más eficiente y económica de moverse. Compra los billetes en quioscos ('tabacchi') o estaciones antes de subir."),
    "seguridad" to DetailItem("Cuidado con los Carteristas", R.drawable.seguridad, "En zonas turísticas muy concurridas, como el Coliseo o el metro, es importante estar atento. Usa bolsos cruzados, no dejes el móvil sobre la mesa y mantén tus pertenencias siempre a la vista.")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navController: NavHostController, id: String?, type: ScreenType) {
    val itemData = detailDatabase[id]

    Scaffold(
        topBar = {
            TopAppBar(
                // ✨ CORRECCIÓN 3: Accedemos a los datos por su nombre (itemData.title).
                title = { Text(itemData?.title ?: "Detalle") },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = Color.Transparent
    ) { paddingValues ->
        if (itemData != null) {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())) {
                Image(
                    painter = painterResource(id = itemData.imageResId),
                    contentDescription = itemData.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    contentScale = ContentScale.Crop
                )
                Column(Modifier.padding(16.dp)) {
                    Text(text = itemData.title, style = MaterialTheme.typography.headlineLarge)
                    Spacer(Modifier.height(16.dp))
                    Text(text = itemData.description, style = MaterialTheme.typography.bodyLarge)
                }
            }
        } else {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Elemento no encontrado") }
        }
    }
}
