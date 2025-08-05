package com.vanshika.shoppingappwithcompose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay

@Composable
fun ProductList(
    products: List<Product>,
    onAddToCart: (String, Int) -> Unit
) {
    LazyColumn {
        itemsIndexed(products) {index, product ->

            var isVisible by remember { mutableStateOf(false) }

            LaunchedEffect(Unit){
                delay(index * 200L)
                isVisible = true
            }
            AnimatedVisibility(
                visible = isVisible,
                enter = fadeIn() + slideInVertically(initialOffsetY = {it/4}),
                exit = fadeOut()
            ) {
                ProductCard(
                    productName = product.name,
                    price = product.price,
                    rating = product.rating,
                    imageId = product.image,
                    onAddToCart = onAddToCart
                )
            }
        }
    }
}

fun getSampleProducts(): List<Product> = listOf(
    Product("Pink Flowers", "₹6,999", "⭐ 4.5 (120 Reviews)", R.drawable.pinkflower),
    Product("Roses", "₹5,499", "⭐ 4.2 (90 Reviews)", R.drawable.roses),
    Product("White Flower", "₹4,799", "⭐ 4.3 (110 Reviews)", R.drawable.whiteflower),
    Product("Purple Flowers", "₹6,199", "⭐ 4.6 (150 Reviews)", R.drawable.purpleflowers)
)