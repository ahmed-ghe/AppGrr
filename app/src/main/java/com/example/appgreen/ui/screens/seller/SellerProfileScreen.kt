package com.example.appgreen.ui.screens.seller

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest

// Data models
data class Product(
    val id: Int,
    val title: String,
    val imageUrl: String,
    val isRent: Boolean,
    val price: String
)

data class Review(
    val id: Int,
    val reviewerName: String,
    val rating: Float,
    val comment: String,
    val date: String
)

@Composable
fun SellerProfileScreen(
    onBackClick: () -> Unit = {},
    onHomeClick: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf(0) }
    var selectedNavIndex by remember { mutableStateOf(0) }

    // Sample products matching the screenshot
    val products = remember {
        listOf(
            Product(
                id = 1,
                title = "جرار زراعي Chery 70 HP",
                imageUrl = "https://images.unsplash.com/photo-1592417817098-8f3d6eb19675?auto=format&fit=crop&w=400&q=80",
                isRent = true,
                price = "15,000 دج / اليوم"
            ),
            Product(
                id = 2,
                title = "طماطم طازجة ممتازة",
                imageUrl = "https://images.unsplash.com/photo-1595855759920-86582396756a?auto=format&fit=crop&w=400&q=80",
                isRent = false,
                price = "150 دج / كغ"
            ),
            Product(
                id = 3,
                title = "زيت زيتون بكر ممتاز",
                imageUrl = "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?auto=format&fit=crop&w=400&q=80",
                isRent = false,
                price = "1,200 دج / لتر"
            ),
            Product(
                id = 4,
                title = "آلة جز العشب محترفة",
                imageUrl = "https://images.unsplash.com/photo-1563245372-f21724e3856d?auto=format&fit=crop&w=400&q=80",
                isRent = true,
                price = "3,500 دج / اليوم"
            )
        )
    }

    // Sample reviews
    val reviews = remember {
        listOf(
            Review(1, "عمر الفاروق", 5.0f, "مزرعة نموذجية ممتازة، تعامل جد راقي وسرعة في تلبية الطلبات.", "منذ يومين"),
            Review(2, "صلاح الدين", 4.8f, "الجرار المستأجر كان في حالة ممتازة ونظيف جداً. السعر مناسب.", "منذ أسبوع"),
            Review(3, "بلال محمد", 4.5f, "المنتجات طازجة وذات جودة عالية جداً، سأشتري مجدداً بالتأكيد.", "منذ أسبوعين")
        )
    }

    // Force RTL local layout direction for Arabic support
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color(0xFFF9F9F6),
            topBar = {
                // Top Action Bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .background(Color.White)
                        .padding(horizontal = 8.dp)
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.align(Alignment.CenterStart)
                      ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع",
                            tint = Color(0xFF1B5E38)
                        )
                    }
                    Text(
                        text = "ملف البائع",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E38),
                        modifier = Modifier.align(Alignment.Center)
                    )
                    IconButton(
                        onClick = { /* Menu Options */ },
                        modifier = Modifier.align(Alignment.CenterEnd)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "خيارات",
                            tint = Color(0xFF1B5E38)
                        )
                    }
                }
            },
            bottomBar = {
                SellerBottomNavigation(
                    selectedItem = selectedNavIndex,
                    onItemClick = { index ->
                        selectedNavIndex = index
                        if (index == 3) {
                            onHomeClick()
                        }
                    }
                )
            }
        ) { paddingValues ->
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                // Header section spanning both columns
                item(span = { GridItemSpan(2) }) {
                    SellerHeaderCard()
                }

                // Tabs section spanning both columns
                item(span = { GridItemSpan(2) }) {
                    SellerTabs(
                        selectedTab = selectedTab,
                        onTabSelected = { selectedTab = it }
                    )
                }

                // Conditional contents based on tabs
                when (selectedTab) {
                    0 -> {
                        // Display all products
                        itemsIndexed(products) { index, product ->
                            val isRightItem = index % 2 == 0
                            ProductCard(
                                product = product,
                                modifier = Modifier.padding(
                                    start = if (isRightItem) 16.dp else 8.dp,
                                    end = if (isRightItem) 8.dp else 16.dp,
                                    top = 16.dp
                                )
                            )
                        }
                    }
                    1 -> {
                        // Display rent items only
                        val rentProducts = products.filter { it.isRent }
                        itemsIndexed(rentProducts) { index, product ->
                            val isRightItem = index % 2 == 0
                            ProductCard(
                                product = product,
                                modifier = Modifier.padding(
                                    start = if (isRightItem) 16.dp else 8.dp,
                                    end = if (isRightItem) 8.dp else 16.dp,
                                    top = 16.dp
                                )
                            )
                        }
                    }
                    2 -> {
                        // Display reviews (full width list)
                        itemsIndexed(
                            items = reviews,
                            span = { _, _ -> GridItemSpan(2) }
                        ) { _, review ->
                            ReviewItem(
                                review = review,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SellerHeaderCard() {
    // Green gradient matching the image
    val headerGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF2A6F4E), // Lighter green at top
            Color(0xFF16462C)  // Darker green at bottom
        )
    )

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(headerGradient)
                .padding(top = 16.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Circular Avatar with White Border
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(Color.White.copy(alpha = 0.15f), shape = CircleShape)
                    .padding(3.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&w=150&q=80")
                        .crossfade(true)
                        .build(),
                    contentDescription = "صورة ملف البائع",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Seller Name
            Text(
                text = "مزرعة الأمل الأخضر",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Location
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = null,
                    tint = Color(0xFFC8E6C9),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "ولاية البليدة، متيجة",
                    color = Color(0xFFC8E6C9),
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Stats box
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .background(Color.Black.copy(alpha = 0.15f), shape = RoundedCornerShape(16.dp))
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Column 1 (Rating)
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "4.8",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFFFFC107),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = "التقييم",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 11.sp
                    )
                }

                // Vertical Divider
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(36.dp)
                        .background(Color.White.copy(alpha = 0.2f))
                )

                // Column 2 (Sales)
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "124",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "مبيعات",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 11.sp
                    )
                }

                // Vertical Divider
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(36.dp)
                        .background(Color.White.copy(alpha = 0.2f))
                )

                // Column 3 (Active Ads)
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "12",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "إعلان نشط",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Action Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // "متابعة" Button (Filled, Light Background)
                Button(
                    onClick = { /* Follow click */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFECEFF1).copy(alpha = 0.9f),
                        contentColor = Color(0xFF16462C)
                    ),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Text(
                        text = "متابعة",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }

                // "تواصل معه" Button (Outlined, White Border)
                OutlinedButton(
                    onClick = { /* Contact click */ },
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.White
                    ),
                    border = BorderStroke(1.2.dp, Color.White),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Text(
                        text = "تواصل معه",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
fun SellerTabs(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    val tabs = listOf("منتجاته", "للإيجار", "التقييمات")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            tabs.forEachIndexed { index, title ->
                val isSelected = selectedTab == index
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onTabSelected(index) }
                        .padding(top = 14.dp, bottom = 12.dp)
                ) {
                    Text(
                        text = title,
                        fontSize = 15.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) Color(0xFF16462C) else Color(0xFF8E8E93)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .height(3.dp)
                            .background(
                                color = if (isSelected) Color(0xFF16462C) else Color.Transparent,
                                shape = RoundedCornerShape(1.5.dp)
                            )
                    )
                }
            }
        }
        // Sub-divider line below all tabs
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color(0xFFEEEEEE))
        )
    }
}

@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(210.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Product Image (fills card)
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(product.imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = product.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Badge - Top End (Top-Right in RTL)
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .background(
                        color = if (product.isRent) Color(0xFF1B5E38) else Color(0xFFECEFF1),
                        shape = RoundedCornerShape(6.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = if (product.isRent) "للإيجار" else "للبيع",
                    color = if (product.isRent) Color.White else Color(0xFF2E7D52),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Dark gradient overlay at bottom for details
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f))
                        )
                    )
                    .padding(10.dp)
            ) {
                Column {
                    Text(
                        text = product.title,
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = product.price,
                        color = Color(0xFFC8E6C9),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
fun ReviewItem(
    review: Review,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = review.reviewerName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color(0xFF1C1C1E)
                )
                Text(
                    text = review.date,
                    fontSize = 12.sp,
                    color = Color(0xFF8E8E93)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Rating Stars
            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(5) { index ->
                    val starTint = if (index < review.rating.toInt()) {
                        Color(0xFFFFC107)
                    } else {
                        Color(0xFFE0E0E0)
                    }
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = starTint,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = review.rating.toString(),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = review.comment,
                fontSize = 13.sp,
                color = Color(0xFF48484A),
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun SellerBottomNavigation(
    selectedItem: Int,
    onItemClick: (Int) -> Unit
) {
    val items = listOf(
        Triple("حسابي", Icons.Default.Person, 0),
        Triple("الأرشيف", Icons.Default.Archive, 1),
        Triple("السوق", Icons.Default.Store, 2),
        Triple("الرئيسية", Icons.Default.Home, 3)
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { (label, icon, index) ->
                val isSelected = selectedItem == index
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable { onItemClick(index) }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    if (isSelected) {
                        // Capsule behind icon for the selected navigation item
                        Box(
                            modifier = Modifier
                                .width(52.dp)
                                .height(28.dp)
                                .background(Color(0xFFE2F6EC), shape = RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = label,
                                tint = Color(0xFF1B5E38),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    } else {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = Color(0xFF8E8E93),
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = label,
                        color = if (isSelected) Color(0xFF1B5E38) else Color(0xFF8E8E93),
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }
    }
}
