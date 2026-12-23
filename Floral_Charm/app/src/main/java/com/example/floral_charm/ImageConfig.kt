package com.example.floral_charm

import android.util.Log

public object ImageConfig {

    // Для фотографий в папке assets
    public fun getImagePath(imageName: String): String {
        Log.d("ImageConfig", "Getting image path for: $imageName")
        return "file:///android_asset/img/$imageName"
    }

    public fun getImageResource(imageName: String): Int {
        Log.d("ImageConfig", "Getting image resource for: $imageName")
        return when {
            // 🌹 Розы
            imageName.contains("Juliet", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Keira", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Patience", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Darcey", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("OHara", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Peony-Pink", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Princess-Miyuki", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Princess-Hitomi", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Romantic-Antike", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Caramel-Antike", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Avalanche", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Vendela", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Aqua", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Jumilia", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Escimo", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("High-Magic", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Freedom", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Mondial", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Red-Naomi", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("White-Naomi", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("David-Austin", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Garden-Spirit", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Wedding-Spirit", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Mimi-Eden", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Snowflake", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Majolica", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Pink-Majolica", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Romantic-Pink", ignoreCase = true) -> R.drawable.ic_flower_placeholder

            // 🌸 Лилии
            imageName.contains("Navona", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Lollypop", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Matrix", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Landini", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Citronella", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Stargazer", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Casa-Blanca", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Mona-Lisa", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Acapulco", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Salmon-Star", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Regale", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("African-Queen", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Golden-Splendor", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Pink-Perfection", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Royal-Sun", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Ercolano", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Samur", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Donau", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Conca-Or", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Robina", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Silk-Road", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Scheherazade", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Claude-Shride", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Russian-Morning", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Arabian-Night", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Album", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Bellingham", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Afterglow", ignoreCase = true) -> R.drawable.ic_flower_placeholder

            // 🌼 Нарциссы
            imageName.contains("Dutch-Master", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Golden-Harvest", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Mount-Hood", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("February-Gold", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Jetfire", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Peeping-Tom", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Tahiti", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Cheerfulness", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Rip-van-Winkle", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Carlton", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Ice-Follies", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Salome", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Pink-Charm", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Actaea", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Barrett-Browning", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Polar-Ice", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Thalia", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Hawera", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Ice-Wings", ignoreCase = true) -> R.drawable.ic_flower_placeholder

            // 🌷 Тюльпаны
            imageName.contains("Apricot-Beauty", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Yokohama", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Christmas-Dream", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Monte-Carlo", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Foxtrot", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Peach-Blossom", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Negrita", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Barcelona", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Gavota", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Apeldoorn", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Ollioules", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Ad-Rem", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Angelique", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Lilac-Perfection", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Double-Shirley", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Mount-Tacoma", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Wirosa", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Dream-Touch", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Black-Parrot", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Apricot-Parrot", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Estella-Rijnveld", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Flaming-Parrot", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Blue-Parrot", ignoreCase = true) -> R.drawable.ic_flower_placeholder
            imageName.contains("Texas-Flame", ignoreCase = true) -> R.drawable.ic_flower_placeholder

            else -> {
                Log.w("ImageConfig", "Image not found in resources, using placeholder for: $imageName")
                R.drawable.ic_flower_placeholder
            }
        }
    }
}