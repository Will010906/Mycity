import com.example.mycity.R
import com.example.mycity.model.MyCity

object LocalMyCityDataProvider {
    // 🏆 Constantes de Resource ID para las Categorías
    val CATEGORY_CAFE = R.string.cafeteria
    val CATEGORY_RESTAURANT = R.string.restaurantes
    val CATEGORY_PARK = R.string.parques
    val CATEGORY_MALL = R.string.centros_comerciales

    // 🗺️ Lista COMPLETA de todas las recomendaciones de la ciudad
    val allRecommendations: List<MyCity> = listOf(
        // --- 1. CAFETERÍAS (3 Recomendaciones) ---
        MyCity(
            id = 101,
            categoryResourceId = CATEGORY_CAFE,
            titleResourceId = R.string.cafe_central_title,
            subtitleResourceId = R.string.cafe_central_subtitle,
            imageResourceId = R.drawable.cafeteria,
            myCityImageBanner = R.drawable.cafeteria_banner,
            myCityDetails = R.string.cafe_central_detail
        ),
        MyCity(
            id = 102,
            categoryResourceId = CATEGORY_CAFE,
            titleResourceId = R.string.cafe_el_rincon_title,
            subtitleResourceId = R.string.cafe_el_rincon_subtitle,
            imageResourceId = R.drawable.cafeteria,
            myCityImageBanner = R.drawable.cafeteria_banner,
            myCityDetails = R.string.cafe_el_rincon_detail
        ),
        MyCity(
            id = 103,
            categoryResourceId = CATEGORY_CAFE,
            titleResourceId = R.string.cafe_gourmet_title,
            subtitleResourceId = R.string.cafe_gourmet_subtitle,
            imageResourceId = R.drawable.cafeteria,
            myCityImageBanner = R.drawable.cafeteria_banner,
            myCityDetails = R.string.cafe_gourmet_detail
        ),

        // --- 2. RESTAURANTES (3 Recomendaciones) ---
        MyCity(
            id = 201,
            categoryResourceId = CATEGORY_RESTAURANT,
            titleResourceId = R.string.rest_sabor_mex_title,
            subtitleResourceId = R.string.rest_sabor_mex_subtitle,
            imageResourceId = R.drawable.restaurante,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.rest_sabor_mex_detail
        ),
        MyCity(
            id = 202,
            categoryResourceId = CATEGORY_RESTAURANT,
            titleResourceId = R.string.rest_la_pasta_title,
            subtitleResourceId = R.string.rest_la_pasta_subtitle,
            imageResourceId = R.drawable.restaurante,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.rest_la_pasta_detail
        ),
        MyCity( // ¡Tercera recomendación para Restaurantes!
            id = 203,
            categoryResourceId = CATEGORY_RESTAURANT,
            titleResourceId = R.string.rest_sushi_fan_title,
            subtitleResourceId = R.string.rest_sushi_fan_subtitle,
            imageResourceId = R.drawable.restaurante,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.rest_sushi_fan_detail
        ),

        // --- 3. PARQUES (3 Recomendaciones) ---
        MyCity(
            id = 301,
            categoryResourceId = CATEGORY_PARK,
            titleResourceId = R.string.parque_central_title,
            subtitleResourceId = R.string.parque_central_subtitle,
            imageResourceId = R.drawable.parque,
            myCityImageBanner = R.drawable.parque_banner,
            myCityDetails = R.string.parque_central_detail
        ),
        MyCity( // ¡Segunda recomendación para Parques!
            id = 302,
            categoryResourceId = CATEGORY_PARK,
            titleResourceId = R.string.parque_botanico_title,
            subtitleResourceId = R.string.parque_botanico_subtitle,
            imageResourceId = R.drawable.parque,
            myCityImageBanner = R.drawable.parque_banner,
            myCityDetails = R.string.parque_botanico_detail
        ),
        MyCity( // ¡Tercera recomendación para Parques!
            id = 303,
            categoryResourceId = CATEGORY_PARK,
            titleResourceId = R.string.parque_deportivo_title,
            subtitleResourceId = R.string.parque_deportivo_subtitle,
            imageResourceId = R.drawable.parque,
            myCityImageBanner = R.drawable.parque_banner,
            myCityDetails = R.string.parque_deportivo_detail
        ),

        // --- 4. CENTROS COMERCIALES (3 Recomendaciones) ---
        MyCity(
            id = 401,
            categoryResourceId = CATEGORY_MALL,
            titleResourceId = R.string.mall_galaxy_title,
            subtitleResourceId = R.string.mall_galaxy_subtitle,
            imageResourceId = R.drawable.centrocomercial,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.mall_galaxy_detail
        ),
        MyCity(
            id = 402,
            categoryResourceId = CATEGORY_MALL,
            titleResourceId = R.string.mall_plaza_norte_title,
            subtitleResourceId = R.string.mall_plaza_norte_subtitle,
            imageResourceId = R.drawable.centrocomercial,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.mall_plaza_norte_detail
        ),
        MyCity(
            id = 403,
            categoryResourceId = CATEGORY_MALL,
            titleResourceId = R.string.mall_outlets_title,
            subtitleResourceId = R.string.mall_outlets_subtitle,
            imageResourceId = R.drawable.centrocomercial,
            myCityImageBanner = R.drawable.restaurante_banner,
            myCityDetails = R.string.mall_outlets_detail
        )
    )

    // El defaultMyCity ya no es necesario para el ViewModel, lo eliminamos o lo definimos mejor:
    val defaultMyCity = allRecommendations[0]

    // 🔍 Función 1: Obtener la lista de CATEGORÍAS ÚNICAS
    fun getCategories(): List<Int> {
        return allRecommendations.map { it.categoryResourceId }.distinct()
    }

    // 🔍 Función 2: Obtener las recomendaciones para una CATEGORÍA específica
    fun getRecommendationsByCategory(categoryResourceId: Int): List<MyCity> {
        return allRecommendations.filter { it.categoryResourceId == categoryResourceId }
    }
}