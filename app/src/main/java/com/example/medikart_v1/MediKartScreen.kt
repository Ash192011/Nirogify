package com.example.medikart_v1

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ── Design tokens ─────────────────────────────────────────────────
private val MKGreenPrimary  = Color(0xFF2E7D32)
private val MKGreenDark     = Color(0xFF1B5E20)
private val MKGreenLight    = Color(0xFF43A047)
private val MKAccentLime    = Color(0xFFAED581)
private val MKPageBg        = Color(0xFFF1F8E9)
private val MKHeaderGrad    = Brush.verticalGradient(listOf(Color(0xFF1B5E20), Color(0xFF2E7D32)))
private val MKButtonGrad    = Brush.verticalGradient(listOf(Color(0xFF43A047), Color(0xFF1B5E20)))

data class Promotion(val imageRes: Int)
data class ProductCategory(val id: String, val name: String, val imageRes: Int)
data class Product(val id: String, val name: String, val description: String, val price: Float, val imageRes: Int, val categoryId: String)

object MockData {
    val promotions = listOf(
        Promotion(R.drawable.promo_banner_1),
        Promotion(R.drawable.promo_banner_2)
    )
    val categories = listOf(
        ProductCategory("tablets", "Tablets", R.drawable.category_tablets),
        ProductCategory("syrups", "Syrups", R.drawable.category_syrups),
        ProductCategory("first_aid", "First Aid", R.drawable.category_first_aid),
        ProductCategory("vitamins", "Vitamins", R.drawable.category_vitamins),
        ProductCategory("baby_care", "Baby Care", R.drawable.category_baby_care),
        ProductCategory("personal_care", "Personal Care", R.drawable.category_personal_care)
    )
    val allProducts = listOf(
        Product("prod_1", "Crocin Advance", "500mg, 20 Tablets", 20.0f, R.drawable.item_crocin, "tablets"),
        Product("prod_2", "Dettol Liquid", "200ml Antiseptic", 85.0f, R.drawable.item_dettol, "first_aid"),
        Product("prod_3", "Band-Aid", "100 Strips", 99.0f, R.drawable.item_band_aid, "first_aid"),
        Product("prod_4", "Benadryl Syrup", "150ml for Cough", 120.0f, R.drawable.category_syrups, "syrups"),
        Product("prod_5", "Revital H", "30 Capsules", 310.0f, R.drawable.category_vitamins, "vitamins"),
        Product("prod_6", "Himalaya Baby Powder", "400g", 250.0f, R.drawable.category_baby_care, "baby_care")
    )
    fun getProductsForCategory(categoryId: String): List<Product> {
        return allProducts.filter { it.categoryId == categoryId }
    }
}

@Composable
fun MediKartFeature(onBack: () -> Unit) {
    var currentSubScreen by remember { mutableStateOf("home") }
    var selectedCategoryId by remember { mutableStateOf<String?>(null) }
    val cart = remember { mutableStateMapOf<Product, Int>() }

    when (currentSubScreen) {
        "home" -> MediKartScreen(
            onBack = onBack,
            cart = cart,
            onCategoryClick = { categoryId ->
                selectedCategoryId = categoryId
                currentSubScreen = "category_products"
            },
            onCartClick = { currentSubScreen = "cart" },
            onUpdateCart = { product, quantity ->
                if (quantity > 0) cart[product] = quantity else cart.remove(product)
            }
        )
        "category_products" -> {
            val category = MockData.categories.find { it.id == selectedCategoryId }
            if (category != null) {
                CategoryProductScreen(
                    category = category,
                    cart = cart,
                    onBack = { currentSubScreen = "home" },
                    onUpdateCart = { product, quantity ->
                        if (quantity > 0) cart[product] = quantity else cart.remove(product)
                    }
                )
            }
        }
        "cart" -> CartScreen(
            cart = cart,
            onBack = { currentSubScreen = "home" },
            onUpdateCart = { product, quantity ->
                if (quantity > 0) cart[product] = quantity else cart.remove(product)
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MediKartScreen(
    onBack: () -> Unit,
    cart: Map<Product, Int>,
    onCategoryClick: (String) -> Unit,
    onCartClick: () -> Unit,
    onUpdateCart: (Product, Int) -> Unit
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val filteredProducts =
        if (searchQuery.isBlank()) MockData.allProducts
        else MockData.allProducts.filter { it.name.contains(searchQuery, ignoreCase = true) }

    val cartItemCount = cart.values.sum()

    Box(modifier = Modifier.fillMaxSize().background(MKPageBg)) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {

            // ── Header ────────────────────────────────────────────
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MKHeaderGrad)
                        .padding(top = 36.dp, bottom = 20.dp, start = 8.dp, end = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                IconButton(onClick = onBack) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("NirogiKart", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color.White)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = MKAccentLime, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        "Danapur, Khagaul, Patna, Bihar",
                                        fontSize = 12.sp,
                                        color = MKAccentLime,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }

                        // Cart badge button
                        Box(contentAlignment = Alignment.TopEnd) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.2f))
                                    .clickable { onCartClick() },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", tint = Color.White, modifier = Modifier.size(26.dp))
                            }
                            if (cartItemCount > 0) {
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(MKAccentLime),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(cartItemCount.toString(), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MKGreenDark)
                                }
                            }
                        }
                    }
                }
            }

            // ── Search bar ────────────────────────────────────────
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Search medicines & products", color = MKGreenPrimary.copy(alpha = 0.5f)) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MKGreenLight) },
                        shape = RoundedCornerShape(50),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MKGreenLight,
                            unfocusedBorderColor = MKGreenPrimary.copy(alpha = 0.3f),
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White
                        ),
                        singleLine = true
                    )
                }
            }

            // ── Promotions ────────────────────────────────────────
            item {
                MKSectionTitle("🏷  Deals & Promotions")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(MockData.promotions) { promotion ->
                        Image(
                            painter = painterResource(id = promotion.imageRes),
                            contentDescription = "Promotion",
                            modifier = Modifier
                                .width(300.dp)
                                .height(150.dp)
                                .shadow(6.dp, RoundedCornerShape(16.dp))
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            // ── Categories ────────────────────────────────────────
            item {
                MKSectionTitle("🗂  Shop by Category")
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .height(240.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(MockData.categories) { category ->
                        MKCategoryCard(category, onClick = { onCategoryClick(category.id) })
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            // ── Products ──────────────────────────────────────────
            item {
                MKSectionTitle(if (searchQuery.isBlank()) "💊  Popular Products" else "🔍  Search Results")
            }
            items(filteredProducts) { product ->
                MKProductCard(
                    product = product,
                    quantity = cart.getOrDefault(product, 0),
                    onQuantityChange = { newQuantity -> onUpdateCart(product, newQuantity) }
                )
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryProductScreen(
    category: ProductCategory,
    cart: Map<Product, Int>,
    onBack: () -> Unit,
    onUpdateCart: (Product, Int) -> Unit
) {
    val products = MockData.getProductsForCategory(category.id)

    Box(modifier = Modifier.fillMaxSize().background(MKPageBg)) {
        Column {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MKHeaderGrad)
                    .padding(top = 36.dp, bottom = 20.dp, start = 8.dp, end = 22.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(category.name, fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color.White)
                        Text("Browse all ${category.name.lowercase()} products", fontSize = 12.sp, color = MKAccentLime)
                    }
                }
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                if (products.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("No products found in this category.", textAlign = TextAlign.Center, color = MKGreenPrimary.copy(alpha = 0.6f), fontSize = 16.sp)
                        }
                    }
                } else {
                    items(products) { product ->
                        MKProductCard(
                            product = product,
                            quantity = cart.getOrDefault(product, 0),
                            onQuantityChange = { newQuantity -> onUpdateCart(product, newQuantity) }
                        )
                    }
                }
                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    cart: Map<Product, Int>,
    onBack: () -> Unit,
    onUpdateCart: (Product, Int) -> Unit
) {
    val total = cart.entries.sumOf { (product, quantity) -> (product.price * quantity).toDouble() }

    Box(modifier = Modifier.fillMaxSize().background(MKPageBg)) {
        Column {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MKHeaderGrad)
                    .padding(top = 36.dp, bottom = 20.dp, start = 8.dp, end = 22.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Your Cart", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color.White)
                        Text(
                            if (cart.isEmpty()) "No items yet" else "${cart.values.sum()} item(s) added",
                            fontSize = 12.sp, color = MKAccentLime
                        )
                    }
                }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = if (cart.isNotEmpty()) 140.dp else 24.dp)
                ) {
                    if (cart.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier.fillMaxWidth().padding(48.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = MKGreenPrimary.copy(alpha = 0.3f), modifier = Modifier.size(72.dp))
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text("Your cart is empty.", fontSize = 18.sp, color = MKGreenPrimary.copy(alpha = 0.5f))
                                }
                            }
                        }
                    } else {
                        items(cart.keys.toList()) { product ->
                            MKProductCard(
                                product = product,
                                quantity = cart.getOrDefault(product, 0),
                                onQuantityChange = { newQuantity -> onUpdateCart(product, newQuantity) }
                            )
                        }
                    }
                }

                // Checkout bar pinned at bottom
                if (cart.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .shadow(12.dp, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                            .background(Color.White)
                            .padding(20.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Grand Total", fontSize = 14.sp, color = MKGreenPrimary.copy(alpha = 0.7f))
                                Text("₹%.2f".format(total), fontWeight = FontWeight.ExtraBold, fontSize = 22.sp, color = MKGreenDark)
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .shadow(6.dp, RoundedCornerShape(14.dp), ambientColor = MKGreenDark.copy(alpha = 0.3f), spotColor = MKGreenDark.copy(alpha = 0.3f))
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(MKButtonGrad)
                                    .clickable { /* TODO */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text("PROCEED TO CHECKOUT  →", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}

// ── Shared UI components ──────────────────────────────────────────

@Composable
private fun MKSectionTitle(title: String) {
    Text(
        text = title,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = MKGreenDark,
        modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 16.dp)
    )
}

@Composable
private fun MKCategoryCard(category: ProductCategory, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(14.dp), ambientColor = MKGreenPrimary.copy(alpha = 0.1f), spotColor = MKGreenPrimary.copy(alpha = 0.1f))
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {
        Image(
            painter = painterResource(id = category.imageRes),
            contentDescription = category.name,
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(category.name, fontSize = 14.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center, color = MKGreenDark)
    }
}

@Composable
private fun MKProductCard(product: Product, quantity: Int, onQuantityChange: (Int) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(4.dp, RoundedCornerShape(12.dp), ambientColor = MKGreenPrimary.copy(alpha = 0.08f), spotColor = MKGreenPrimary.copy(alpha = 0.08f))
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = product.imageRes),
                contentDescription = product.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MKGreenDark)
                Text(product.description, fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                Text("₹%.2f".format(product.price), fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = MKGreenLight)
            }
            Spacer(modifier = Modifier.width(8.dp))
            MKQuantitySelector(quantity = quantity, onQuantityChange = onQuantityChange)
        }
    }
}

@Composable
private fun MKQuantitySelector(quantity: Int, onQuantityChange: (Int) -> Unit) {
    if (quantity == 0) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(MKButtonGrad)
                .clickable { onQuantityChange(1) }
                .padding(horizontal = 18.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("ADD", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 13.sp)
        }
    } else {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(MKButtonGrad)
        ) {
            IconButton(onClick = { onQuantityChange(quantity - 1) }, modifier = Modifier.size(36.dp)) {
                Icon(Icons.Default.Delete, contentDescription = "Decrease", tint = Color.White, modifier = Modifier.size(18.dp))
            }
            Text(quantity.toString(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.padding(horizontal = 4.dp))
            IconButton(onClick = { onQuantityChange(quantity + 1) }, modifier = Modifier.size(36.dp)) {
                Icon(Icons.Default.Add, contentDescription = "Increase", tint = Color.White, modifier = Modifier.size(18.dp))
            }
        }
    }
}