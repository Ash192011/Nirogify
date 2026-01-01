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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ✅✅✅ FIX: DEFINE THE DATA CLASSES AT THE TOP LEVEL ✅✅✅
data class Promotion(val imageRes: Int)
data class ProductCategory(val id: String, val name: String, val imageRes: Int)
data class Product(val id: String, val name: String, val description: String, val price: Float, val imageRes: Int, val categoryId: String)


// --- Mock Data Repository (In a real app, this would be in a ViewModel) ---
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


/**
 * Main Composable that orchestrates the navigation within the MediKart feature.
 */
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
        if (searchQuery.isBlank()) {
            MockData.allProducts
        } else {
            MockData.allProducts.filter { it.name.contains(searchQuery, ignoreCase = true) }
        }

    Scaffold(
        topBar = { TopBar(onBack) },
        floatingActionButton = {
            FloatingActionButton(onClick = onCartClick) {
                Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF0F0F0))
        ) {
            item { SearchBar(value = searchQuery, onValueChange = { searchQuery = it }) }
            item {
                SectionTitle("Deals & Promotions")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(MockData.promotions) { promotion ->
                        Image(
                            painter = painterResource(id = promotion.imageRes),
                            contentDescription = "Promotion",
                            modifier = Modifier
                                .width(300.dp)
                                .height(150.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
            item {
                SectionTitle("Shop by Category")
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .height(240.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(MockData.categories) { category ->
                        CategoryCard(category, onClick = { onCategoryClick(category.id) })
                    }
                }
            }
            item { SectionTitle(if (searchQuery.isBlank()) "Popular Products" else "Search Results") }
            items(filteredProducts) { product ->
                ProductCard(
                    product = product,
                    quantity = cart.getOrDefault(product, 0),
                    onQuantityChange = { newQuantity -> onUpdateCart(product, newQuantity) }
                )
            }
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
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(category.name, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .background(Color(0xFFF0F0F0))) {
            if (products.isEmpty()) {
                item {
                    Text(
                        "No products found in this category.",
                        modifier = Modifier.padding(16.dp),
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                items(products) { product ->
                    ProductCard(
                        product = product,
                        quantity = cart.getOrDefault(product, 0),
                        onQuantityChange = { newQuantity -> onUpdateCart(product, newQuantity) }
                    )
                }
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
    // ✅ FIX: Explicitly convert to Double for sumOf
    val total = cart.entries.sumOf { (product, quantity) -> (product.price * quantity).toDouble() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Cart", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            if (cart.isNotEmpty()) {
                Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Grand Total: ₹%.2f".format(total), fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = { /* TODO */ }, modifier = Modifier.fillMaxWidth()) {
                            Text("PROCEED TO CHECKOUT")
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .background(Color(0xFFF0F0F0))) {
            if (cart.isEmpty()) {
                item {
                    Text(
                        "Your cart is empty.",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        textAlign = TextAlign.Center,
                        fontSize = 18.sp
                    )
                }
            } else {
                items(cart.keys.toList()) { product ->
                    ProductCard(
                        product = product,
                        quantity = cart.getOrDefault(product, 0),
                        onQuantityChange = { newQuantity -> onUpdateCart(product, newQuantity) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBar(onBack: () -> Unit) {
    TopAppBar(
        title = {
            Column {
                Text("MediKart", fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Location", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Danapur, Khagaul, Patna, Bihar", fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        },
        navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
    )
}

@Composable
private fun SearchBar(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        placeholder = { Text("Search for medicines & products") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
        shape = RoundedCornerShape(50),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = Color.LightGray,
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White
        ),
        singleLine = true
    )
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 16.dp)
    )
}

@Composable
private fun CategoryCard(category: ProductCategory, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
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
        Text(category.name, fontSize = 14.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
    }
}

@Composable
private fun ProductCard(product: Product, quantity: Int, onQuantityChange: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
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
                Text(product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(product.description, fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                Text("₹%.2f".format(product.price), fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.width(8.dp))
            QuantitySelector(quantity = quantity, onQuantityChange = onQuantityChange)
        }
    }
}

@Composable
private fun QuantitySelector(quantity: Int, onQuantityChange: (Int) -> Unit) {
    if (quantity == 0) {
        Button(onClick = { onQuantityChange(1) }, shape = RoundedCornerShape(8.dp), contentPadding = PaddingValues(horizontal = 16.dp)) {
            Text("ADD")
        }
    } else {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.primary)
        ) {
            IconButton(onClick = { onQuantityChange(quantity - 1) }) {
                Icon(Icons.Default.Delete, contentDescription = "Decrease quantity", tint = Color.White) // ✅ FIX: Use Remove
            }
            Text(text = quantity.toString(), color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp))
            IconButton(onClick = { onQuantityChange(quantity + 1) }) {
                Icon(Icons.Default.Add, contentDescription = "Increase quantity", tint = Color.White)
            }
        }
    }
}
