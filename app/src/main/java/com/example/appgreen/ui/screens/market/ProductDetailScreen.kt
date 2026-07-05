package com.example.appgreen.ui.screens.market

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun ProductDetailScreen(
    product: MarketProduct,
    onBackClick: () -> Unit = {},
    onContactSeller: () -> Unit = {}
) {
    var showOrderDialog by remember { mutableStateOf(false) }
    var quantity by remember { mutableIntStateOf(1) }
    var selectedDays by remember { mutableIntStateOf(1) }
    var isFavorite by remember { mutableStateOf(false) }

    val similarProducts = listOf(
        MarketProduct(
            id = 10,
            title = "جرار ماسي فيرغسون",
            price = "18,000 دج/يوم",
            imageUrl = "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=400",
            isRent = true,
            wilaya = "سطيف",
            rating = 4.6f,
            commission = 900f,
            category = "المعدات"
        ),
        MarketProduct(
            id = 11,
            title = "حصادة آلية",
            price = "22,000 دج/يوم",
            imageUrl = "https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=400",
            isRent = true,
            wilaya = "الجزائر",
            rating = 4.5f,
            commission = 1100f,
            category = "المعدات"
        ),
    )

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5F5F0)),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {
                // صورة المنتج مع شريط التنقل
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                    ) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(product.imageUrl).crossfade(true).build(),
                            contentDescription = product.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        // تدرج شفاف في الأعلى
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Black.copy(0.5f), Color.Transparent)
                                    )
                                )
                        )

                        // أزرار الأعلى
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .statusBarsPadding(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            IconButton(
                                onClick = onBackClick,
                                modifier = Modifier
                                    .background(Color.Black.copy(0.3f), CircleShape)
                                    .size(40.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, null,
                                    tint = Color.White, modifier = Modifier.size(20.dp))
                            }
                            IconButton(
                                onClick = { isFavorite = !isFavorite },
                                modifier = Modifier
                                    .background(Color.Black.copy(0.3f), CircleShape)
                                    .size(40.dp)
                            ) {
                                Icon(
                                    if (isFavorite) Icons.Default.Favorite
                                    else Icons.Default.FavoriteBorder,
                                    null,
                                    tint = if (isFavorite) Color.Red else Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        // شارة بيع/إيجار
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                                .background(
                                    if (product.isRent) Color(0xFF1B5E38) else Color(0xFFE8F5E9),
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                if (product.isRent) "للإيجار" else "للبيع",
                                color = if (product.isRent) Color.White else Color(0xFF1B5E38),
                                fontSize = 13.sp, fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // معلومات المنتج الرئيسية
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = (-16).dp),
                        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {

                            // العنوان والسعر
                            Text(
                                text = product.title,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1C1C1E)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = product.price,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B5E38)
                                )
                                // التقييم
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Star, null,
                                        tint = Color(0xFFFFC107), modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${product.rating} (24 تقييم)",
                                        fontSize = 13.sp, color = Color(0xFF48484A)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // الولاية والفئة
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                InfoChip(Icons.Default.Place, product.wilaya)
                                InfoChip(Icons.Default.Category, product.category)
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // شارة العمولة
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFFF8E1), RoundedCornerShape(12.dp))
                                    .padding(14.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Info, null,
                                        tint = Color(0xFFE65100), modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            "عمولة المنصة: ${product.commission.toInt()} دج",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFFE65100)
                                        )
                                        Text(
                                            "5% من قيمة المعاملة تُوجَّه لحملات التشجير",
                                            fontSize = 11.sp,
                                            color = Color(0xFF795548)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // الوصف
                            Text("وصف المنتج",
                                fontSize = 16.sp, fontWeight = FontWeight.Bold,
                                color = Color(0xFF1C1C1E))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "هذا المنتج من أجود أنواع المعدات الزراعية المتوفرة في المنطقة، " +
                                        "يتميز بكفاءة عالية ومتانة في الاستخدام. مناسب لجميع أنواع الأراضي " +
                                        "الزراعية في ولايات الهضاب العليا. الصيانة الدورية مضمونة.",
                                fontSize = 14.sp,
                                color = Color(0xFF48484A),
                                lineHeight = 22.sp
                            )
                        }
                    }
                }

                // معلومات البائع
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFE2F6EC)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Person, null,
                                    tint = Color(0xFF1B5E38), modifier = Modifier.size(28.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("مزرعة الأمل الأخضر",
                                    fontSize = 15.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1C1C1E))
                                Text("عضو منذ 2022 • 124 مبيعة",
                                    fontSize = 12.sp, color = Color(0xFF8E8E93))
                            }
                            OutlinedButton(
                                onClick = onContactSeller,
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Color(0xFF1B5E38)
                                ),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp, Color(0xFF1B5E38)
                                ),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text("تواصل", fontSize = 13.sp)
                            }
                        }
                    }
                }

                // منتجات مشابهة
                item {
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                        Text("منتجات مشابهة",
                            fontSize = 16.sp, fontWeight = FontWeight.Bold,
                            color = Color(0xFF1C1C1E))
                        Spacer(modifier = Modifier.height(12.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(similarProducts) { similar ->
                                SimilarProductCard(similar)
                            }
                        }
                    }
                }
            }

            // زر الطلب الثابت في الأسفل
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.White)
                    .navigationBarsPadding()
                    .padding(16.dp)
            ) {
                Button(
                    onClick = { showOrderDialog = true },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38))
                ) {
                    Icon(
                        if (product.isRent) Icons.Default.EventAvailable
                        else Icons.Default.ShoppingCart,
                        null, tint = Color.White, modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        if (product.isRent) "احجز الآن" else "اطلب الآن",
                        color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // نافذة تأكيد الطلب
        if (showOrderDialog) {
            OrderConfirmDialog(
                product = product,
                quantity = quantity,
                selectedDays = selectedDays,
                onQuantityChange = { quantity = it },
                onDaysChange = { selectedDays = it },
                onConfirm = { showOrderDialog = false },
                onDismiss = { showOrderDialog = false }
            )
        }
    }
}

@Composable
fun InfoChip(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(
        modifier = Modifier
            .background(Color(0xFFF0F0F0), RoundedCornerShape(20.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = Color(0xFF1B5E38), modifier = Modifier.size(14.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, fontSize = 12.sp, color = Color(0xFF48484A))
    }
}

@Composable
fun SimilarProductCard(product: MarketProduct) {
    Card(
        modifier = Modifier.width(150.dp).height(170.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(product.imageUrl).crossfade(true).build(),
                contentDescription = product.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth().height(100.dp)
                    .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp))
            )
            Column(modifier = Modifier.padding(8.dp)) {
                Text(product.title, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E), maxLines = 1)
                Spacer(modifier = Modifier.height(4.dp))
                Text(product.price, fontSize = 11.sp,
                    color = Color(0xFF1B5E38), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun OrderConfirmDialog(
    product: MarketProduct,
    quantity: Int,
    selectedDays: Int,
    onQuantityChange: (Int) -> Unit,
    onDaysChange: (Int) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    if (product.isRent) "تأكيد الحجز" else "تأكيد الطلب",
                    fontSize = 18.sp, fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E)
                )
                Spacer(modifier = Modifier.height(16.dp))

                if (product.isRent) {
                    // عدد الأيام
                    Text("عدد الأيام:", fontSize = 14.sp, color = Color(0xFF48484A))
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { if (selectedDays > 1) onDaysChange(selectedDays - 1) }) {
                            Icon(Icons.Default.Remove, null, tint = Color(0xFF1B5E38))
                        }
                        Text("$selectedDays يوم",
                            fontSize = 16.sp, fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp))
                        IconButton(onClick = { onDaysChange(selectedDays + 1) }) {
                            Icon(Icons.Default.Add, null, tint = Color(0xFF1B5E38))
                        }
                    }
                } else {
                    // الكمية
                    Text("الكمية:", fontSize = 14.sp, color = Color(0xFF48484A))
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { if (quantity > 1) onQuantityChange(quantity - 1) }) {
                            Icon(Icons.Default.Remove, null, tint = Color(0xFF1B5E38))
                        }
                        Text("$quantity",
                            fontSize = 16.sp, fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp))
                        IconButton(onClick = { onQuantityChange(quantity + 1) }) {
                            Icon(Icons.Default.Add, null, tint = Color(0xFF1B5E38))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))

                // ملخص السعر
                val total = if (product.isRent) selectedDays * 15000 else quantity * 150
                val commission = (total * 0.05).toInt()

                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("المجموع:", color = Color(0xFF48484A), fontSize = 14.sp)
                    Text("$total دج", fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("العمولة (5%):", color = Color(0xFFE65100), fontSize = 13.sp)
                    Text("$commission دج", color = Color(0xFFE65100), fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("إلغاء") }

                    Button(
                        onClick = onConfirm,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38))
                    ) { Text("تأكيد", color = Color.White) }
                }
            }
        }
    }
}
