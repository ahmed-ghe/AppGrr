package com.example.appgreen.ui.screens.market

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest

data class MarketProduct(
    val id: Int,
    val title: String,
    val price: String,
    val imageUrl: String,
    val isRent: Boolean,
    val wilaya: String,
    val rating: Float,
    val commission: Float,
    val category: String
)

@Composable
fun MarketScreen(
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onAddProductClick: () -> Unit = {},
    onProductClick: (MarketProduct) -> Unit = {}
) {
    val categories = listOf("الكل", "المحاصيل", "المعدات", "الأسمدة", "البذور", "الحيوانات")
    var selectedCategory by remember { mutableStateOf("الكل") }
    var selectedFilter by remember { mutableStateOf("الكل") }
    var searchQuery by remember { mutableStateOf("") }

    val allProducts = listOf(
        MarketProduct(1, "جرار زراعي 70 HP", "15,000 دج/يوم",
            "https://images.unsplash.com/photo-1592417817098-8f3d6eb19675?w=400",
            true, "سطيف", 4.8f, 5f, "المعدات"),
        MarketProduct(2, "طماطم طازجة", "150 دج/كغ",
            "https://images.unsplash.com/photo-1595855759920-86582396756a?w=400",
            false, "برج بوعريريج", 4.5f, 3f, "المحاصيل"),
        MarketProduct(3, "زيت زيتون بكر", "1,200 دج/لتر",
            "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=400",
            false, "بجاية", 4.9f, 4f, "المحاصيل"),
        MarketProduct(4, "بذور قمح معتمدة", "800 دج/كغ",
            "https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=400",
            false, "تيارت", 4.3f, 2f, "البذور"),
        MarketProduct(5, "حصادة آلية", "30,000 دج/يوم",
            "https://images.unsplash.com/photo-1601929862217-3b8c2f6b0e0f?w=400",
            true, "المسيلة", 4.7f, 6f, "المعدات"),
        MarketProduct(6, "سماد عضوي", "350 دج/كغ",
            "https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=400",
            false, "قسنطينة", 4.2f, 2f, "الأسمدة"),
        MarketProduct(7, "بطاطا فريشة", "90 دج/كغ",
            "https://images.unsplash.com/photo-1518977676601-b53f82aba655?w=400",
            false, "عين الدفلة", 4.6f, 3f, "المحاصيل"),
        MarketProduct(8, "أغنام عواسي", "45,000 دج/رأس",
            "https://images.unsplash.com/photo-1550595949-9bbb4d00c2e2?w=400",
            false, "الأغواط", 4.4f, 5f, "الحيوانات"),
    )

    val filteredProducts = allProducts.filter { product ->
        val matchesCategory = selectedCategory == "الكل" || product.category == selectedCategory
        val matchesRentFilter = selectedFilter == "الكل" ||
                (selectedFilter == "للبيع" && !product.isRent) ||
                (selectedFilter == "للإيجار" && product.isRent)
        val matchesSearch = searchQuery.isEmpty() ||
                product.title.contains(searchQuery, ignoreCase = true) ||
                product.wilaya.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesRentFilter && matchesSearch
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color(0xFFF5F5F0),
            topBar = {
                MarketTopBar(
                    onBackClick = onBackClick,
                    onAddProductClick = onAddProductClick
                )
            },
            bottomBar = {
                MarketBottomBar(onHomeClick = onHomeClick)
            }
        ) { padding ->
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Search Bar
                item(span = { GridItemSpan(2) }) {
                    SearchBar(
                        query = searchQuery,
                        onQueryChange = { searchQuery = it }
                    )
                }

                // Category Filter
                item(span = { GridItemSpan(2) }) {
                    CategoryFilter(
                        categories = categories,
                        selected = selectedCategory,
                        onSelect = { selectedCategory = it }
                    )
                }

                // Sale/Rent Filter + count
                item(span = { GridItemSpan(2) }) {
                    SaleRentFilter(
                        filters = listOf("الكل", "للبيع", "للإيجار"),
                        selected = selectedFilter,
                        onSelect = { selectedFilter = it },
                        totalCount = filteredProducts.size
                    )
                }

                // Product Grid
                if (filteredProducts.isEmpty()) {
                    item(span = { GridItemSpan(2) }) {
                        EmptyState()
                    }
                } else {
                    items(filteredProducts) { product ->
                        MarketProductCard(product = product, onClick = { onProductClick(product) })
                    }
                }
            }
        }
    }
}

@Composable
fun MarketTopBar(
    onBackClick: () -> Unit,
    onAddProductClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Add Product button
        Button(
            onClick = onAddProductClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38)),
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = null,
                tint = Color.White, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("إضافة", color = Color.White, fontSize = 13.sp)
        }

        // Title
        Text(
            text = "السوق الفلاحي",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color(0xFF1C1C1E)
        )

        // Back button
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع", tint = Color(0xFF1B5E38))
        }
    }
}

@Composable
fun MarketBottomBar(onHomeClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(72.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(
                Triple("الرئيسية", Icons.Default.Home, false),
                Triple("السوق", Icons.Default.Store, true),
                Triple("الخريطة", Icons.Default.Map, false),
                Triple("حسابي", Icons.Default.Person, false)
            ).forEachIndexed { index, (label, icon, isSelected) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable { if (index == 0) onHomeClick() }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .width(56.dp).height(32.dp)
                                .background(Color(0xFFE2F6EC), RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, contentDescription = label,
                                tint = Color(0xFF1B5E38), modifier = Modifier.size(20.dp))
                        }
                    } else {
                        Icon(icon, contentDescription = label,
                            tint = Color(0xFF8E8E93), modifier = Modifier.size(22.dp))
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        label,
                        color = if (isSelected) Color(0xFF1B5E38) else Color(0xFF8E8E93),
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text("ابحث عن منتج أو ولاية...", fontSize = 13.sp) },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF8E8E93))
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF1B5E38),
            unfocusedBorderColor = Color(0xFFE5E5EA),
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        )
    )
}

@Composable
fun CategoryFilter(
    categories: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        itemsIndexed(categories) { _, category ->
            val isSelected = selected == category
            Box(
                modifier = Modifier
                    .background(
                        color = if (isSelected) Color(0xFF1B5E38) else Color.White,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .clickable { onSelect(category) }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = category,
                    color = if (isSelected) Color.White else Color(0xFF48484A),
                    fontSize = 13.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun SaleRentFilter(
    filters: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    totalCount: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$totalCount منتج",
            fontSize = 13.sp,
            color = Color(0xFF8E8E93)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            filters.forEach { filter ->
                val isSelected = selected == filter
                Box(
                    modifier = Modifier
                        .background(
                            color = if (isSelected) Color(0xFFE2F6EC) else Color(0xFFF0F0F0),
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clickable { onSelect(filter) }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = filter,
                        color = if (isSelected) Color(0xFF1B5E38) else Color(0xFF48484A),
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
fun MarketProductCard(
    product: MarketProduct,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // صورة المنتج — تغطي ثلثي البطاقة
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(product.imageUrl).crossfade(true).build(),
                contentDescription = product.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(20.dp))
            )

            // تدرج شفاف في الأسفل
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(0.75f))
                        )
                    )
                    .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
            )

            // شارة بيع/إيجار — زوايا مستديرة بالكامل
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .background(
                        color = if (product.isRent) Color(0xFF1B5E38) else Color(0xFFD4A017),
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text(
                    text = if (product.isRent) "للإيجار" else "للبيع",
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // المعلومات على التدرج
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = product.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = product.price,
                        fontSize = 14.sp,
                        color = Color(0xFFD4A017),
                        fontWeight = FontWeight.Black
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = null,
                            tint = Color(0xFFFFC107), modifier = Modifier.size(12.dp))
                        Text(product.rating.toString(),
                            fontSize = 11.sp, color = Color.White.copy(0.8f))
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    // شارة العمولة ذهبية
                    Box(
                        modifier = Modifier
                            .background(
                                Color(0xFFD4A017).copy(0.2f),
                                RoundedCornerShape(20.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "عمولة ${product.commission.toInt()}%",
                            fontSize = 9.sp,
                            color = Color(0xFFD4A017),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Place, contentDescription = null,
                        tint = Color.White.copy(0.6f), modifier = Modifier.size(11.dp))
                    Text(" ${product.wilaya}",
                        fontSize = 11.sp, color = Color.White.copy(0.6f))
                }
            }
        }
    }
}

@Composable
fun EmptyState() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 60.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Default.SearchOff,
            contentDescription = null,
            tint = Color(0xFFBDBDBD),
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "لا توجد نتائج",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF8E8E93)
        )
        Text(
            text = "حاول تغيير فلاتر البحث",
            fontSize = 13.sp,
            color = Color(0xFFBDBDBD)
        )
    }
}
