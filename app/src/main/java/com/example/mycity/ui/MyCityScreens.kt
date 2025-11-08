package com.example.mycity.ui

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass // IMPORTACIÓN CLAVE
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycity.R
import com.example.mycity.model.MyCity
import com.example.mycity.ui.themes.MyCityTheme


// --- 1. Definición de Destinos de Navegación ---
sealed class MyCityScreen(val route: String) {
    object Category : MyCityScreen("category")
    object RecommendationList : MyCityScreen("recommendation_list")
    object Detail : MyCityScreen("detail")
}

// ----------------------------------------------------------------------
// 2. COMPOSABLE PRINCIPAL (MyCityApp)
// ----------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(
    viewModel: MyCityViewModel = viewModel(),
    windowSizeClass: WindowWidthSizeClass // Recibido desde MainActivity
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()

    val isExpandedScreen = windowSizeClass == WindowWidthSizeClass.Expanded

    if (isExpandedScreen) {
        MyCityExpandedScreen(
            uiState = uiState,
            viewModel = viewModel,
            windowSizeClass = windowSizeClass
        )
    } else {
        MyCityCompactScreen(
            uiState = uiState,
            viewModel = viewModel,
            navController = navController,
            windowSizeClass = windowSizeClass
        )
    }
}

// ----------------------------------------------------------------------
// 3. IMPLEMENTACIÓN COMPACTA (Contiene el NavHost)
// ----------------------------------------------------------------------

@Composable
fun MyCityCompactScreen(
    uiState: MyCityUiState,
    viewModel: MyCityViewModel,
    navController: NavHostController,
    windowSizeClass: WindowWidthSizeClass
) {
    NavHost(
        navController = navController,
        startDestination = MyCityScreen.Category.route
    ) {
        // 1. DESTINO: CATEGORÍAS
        composable(route = MyCityScreen.Category.route) {
            CategoryScreen(
                categoryList = uiState.categoryList,
                onCategoryClick = { categoryId ->
                    viewModel.selectCategory(categoryId)
                    navController.navigate(MyCityScreen.RecommendationList.route)
                }
            )
        }

        // 2. DESTINO: LISTA DE RECOMENDACIONES
        composable(route = MyCityScreen.RecommendationList.route) {
            RecommendationListScreen(
                currentCategory = uiState.currentCategory,
                recommendations = uiState.currentRecommendations,
                onRecommendationClick = { recommendationId ->
                    viewModel.selectRecommendation(recommendationId)
                    navController.navigate(MyCityScreen.Detail.route)
                },
                onBackButtonClick = { navController.popBackStack() },
                windowSizeClass = windowSizeClass
            )
        }

        // 3. DESTINO: DETALLE
        composable(route = MyCityScreen.Detail.route) {
            RecommendationDetailScreen(
                recommendation = uiState.currentRecommendation,
                onBackButtonClick = { navController.popBackStack() },
                windowSizeClass = windowSizeClass
            )
        }
    }
}

// ----------------------------------------------------------------------
// 4. IMPLEMENTACIÓN EXPANDIDA (Tablet/Desktop - Paneles)
// ----------------------------------------------------------------------

@Composable
fun MyCityExpandedScreen(
    uiState: MyCityUiState,
    viewModel: MyCityViewModel,
    windowSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxSize()) {
        // Panel 1: Lista de Categorías (Siempre visible)
        Box(modifier = Modifier.weight(0.7f)) {
            CategoryScreen(
                categoryList = uiState.categoryList,
                onCategoryClick = { categoryId ->
                    viewModel.selectCategory(categoryId)
                }
            )
        }

        // Panel 2: Lista de Recomendaciones
        if (uiState.currentCategory != null) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                RecommendationListScreen(
                    currentCategory = uiState.currentCategory,
                    recommendations = uiState.currentRecommendations,
                    onRecommendationClick = { recommendationId ->
                        viewModel.selectRecommendation(recommendationId)
                    },
                    onBackButtonClick = { /* No usado */ },
                    windowSizeClass = windowSizeClass
                )
            }
        }

        // Panel 3: Detalle de Recomendación
        if (uiState.currentRecommendation != null && uiState.currentCategory != null) {
            Box(
                modifier = Modifier
                    .weight(1.3f)
                    .fillMaxHeight()
            ) {
                RecommendationDetailScreen(
                    recommendation = uiState.currentRecommendation,
                    onBackButtonClick = { /* No usado */ },
                    windowSizeClass = windowSizeClass
                )
            }
        }
    }
}

// ----------------------------------------------------------------------
// 5. DEFINICIÓN DE PANTALLAS Y COMPONENTES (Cuerpos que faltaban)
// ----------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(
    categoryList: List<Int>, // Lista de Resource IDs de las categorías
    onCategoryClick: (Int) -> Unit, // El ID de recurso de la categoría
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text(stringResource(R.string.app_name)) })
        },
        modifier = modifier
    ) { paddingValues ->
        LazyColumn(contentPadding = paddingValues) {
            items(categoryList) { categoryId ->
                CategoryCard(
                    categoryResourceId = categoryId,
                    onClick = { onCategoryClick(categoryId) }
                )
            }
        }
    }
}

@Composable
fun CategoryCard(
    categoryResourceId: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = stringResource(categoryResourceId),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationListScreen(
    currentCategory: Int?,
    recommendations: List<MyCity>,
    onRecommendationClick: (Int) -> Unit,
    onBackButtonClick: () -> Unit,
    windowSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (currentCategory != null) stringResource(currentCategory) else "Recomendaciones") },
                // Lógica de navegación adaptada: Muestra el botón solo si NO es Expanded.
                navigationIcon = if (windowSizeClass != WindowWidthSizeClass.Expanded) {
                    {
                        IconButton(onClick = onBackButtonClick) {
                            Icon(Icons.Filled.ArrowBack, contentDescription = stringResource(R.string.back_button))
                        }
                    }
                } else {
                    { /* Oculto en Expanded */ }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        LazyColumn(contentPadding = paddingValues) {
            items(recommendations) { recommendation ->
                RecommendationCard(
                    recommendation = recommendation,
                    onClick = { onRecommendationClick(recommendation.id) }
                )
            }
        }
    }
}

@Composable
fun RecommendationCard(
    recommendation: MyCity,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Imagen del lugar
            Image(
                painter = painterResource(recommendation.imageResourceId),
                contentDescription = null,
                modifier = Modifier
                    .size(64.dp)
                    .padding(end = 16.dp),
                contentScale = ContentScale.Crop
            )
            Column {
                Text(
                    text = stringResource(recommendation.titleResourceId),
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = stringResource(recommendation.subtitleResourceId),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationDetailScreen(
    recommendation: MyCity?,
    onBackButtonClick: () -> Unit,
    windowSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    if (recommendation == null) {
        Text("Lugar no encontrado", modifier = modifier.padding(16.dp))
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(recommendation.titleResourceId)) },
                // Lógica de navegación adaptada: Muestra el botón solo si NO es Expanded.
                navigationIcon = if (windowSizeClass != WindowWidthSizeClass.Expanded) {
                    {
                        IconButton(onClick = onBackButtonClick) {
                            Icon(Icons.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.back_button))
                        }
                    }
                } else {
                    { /* Oculto en Expanded */ }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        LazyColumn(contentPadding = paddingValues) {
            item {
                // Banner/Imagen grande
                Image(
                    painter = painterResource(recommendation.myCityImageBanner),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
            }
            item {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = stringResource(recommendation.titleResourceId),
                        style = MaterialTheme.typography.headlineLarge,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = stringResource(recommendation.myCityDetails),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}
@Preview(showBackground = true, name = "1. Tarjeta de Categoría")
@Composable
fun CategoryCardPreview() {
    // Usamos el ID de string de Cafeterías como ejemplo
    MyCityTheme {
        CategoryCard(
            categoryResourceId = R.string.cafeteria,
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

// --- VISTA PREVIA 2: RecommendationCard (Tarjeta de Lugar Específico) ---

@Preview(showBackground = true, name = "2. Tarjeta de Recomendación")
@Composable
fun RecommendationCardPreview() {
    // Creamos un objeto MyCity simulado para la vista previa
    val mockRecommendation = MyCity(
        id = 99,
        categoryResourceId = R.string.cafeteria,
        titleResourceId = R.string.cafe_central_title,
        subtitleResourceId = R.string.cafe_central_subtitle,
        imageResourceId = R.drawable.cafeteria,
        myCityImageBanner = R.drawable.cafeteria_banner,
        myCityDetails = R.string.cafe_central_detail
    )

    MyCityTheme {
        RecommendationCard(
            recommendation = mockRecommendation,
            onClick = {},
            modifier = Modifier.padding(8.dp)
        )
    }
}

// --- VISTA PREVIA 3: CategoryScreen (Pantalla de Inicio) ---

@Preview(showSystemUi = true, name = "Pantalla de Categorías")
@Composable
fun CategoryScreenPreview() {
    // Usa los datos reales del DataProvider como datos simulados (mock data)
    val mockCategoryList = LocalMyCityDataProvider.getCategories()

    MyCityTheme {
        CategoryScreen(
            categoryList = mockCategoryList,
            onCategoryClick = {}
        )
    }
}

// --- VISTA PREVIA 4: MyCityApp (Modo Compacto / Teléfono) ---

@Preview(showSystemUi = true, name = "4. App (Compacto)")
@Composable
fun MyCityAppCompactPreview() {
    MyCityTheme {
        // Simula la clase de tamaño para un teléfono
        MyCityApp(
            windowSizeClass = WindowWidthSizeClass.Compact
        )
    }
}

// --- VISTA PREVIA 5: MyCityApp (Modo Expandido / Tablet) ---

@Preview(showSystemUi = true, device = "spec:width=1280dp,height=800dp,dpi=480", name = "5. App (Expandido/Tablet)")
@Composable
fun MyCityAppExpandedPreview() {
    MyCityTheme {
        // Simula la clase de tamaño para una tablet
        MyCityApp(
            windowSizeClass = WindowWidthSizeClass.Expanded
        )
    }
}