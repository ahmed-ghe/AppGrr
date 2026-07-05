package com.example.appgreen.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import coil.request.ImageRequest

data class Campaign(
    val id: Int,
    val title: String,
    val location: String,
    val treesCount: Int,
    val imageUrl: String,
    val status: String
)

data class MarketItem(
    val id: Int,
    val title: String,
    val price: String,
    val imageUrl: String,
    val isRent: Boolean
)

@Composable
fun HomeScreen(
    onMenuClick: () -> Unit = {},
    onMarketClick: () -> Unit = {},
    onMapClick: () -> Unit = {},
    onCampaignsClick: () -> Unit = {},
    onOrdersClick: () -> Unit = {},
    onDonationsClick: () -> Unit = {}
) {
    var showDonateDialog by remember { mutableStateOf(false) }
    var selectedDonationCampaign by remember { mutableStateOf<QuickDonationCampaign?>(null) }
    var showDonationSuccess by remember { mutableStateOf(false) }
    var donatedAmount by remember { mutableStateOf(0) }

    // بيانات حملات التبرع السريع
    val donationCampaigns = remember {
        listOf(
            QuickDonationCampaign(1, "حملة سطيف الخضراء", "سطيف",
                "https://images.unsplash.com/photo-1542601906990-b4d3fb778b09?w=400",
                500000, 320000, 180, "عاجل"),
            QuickDonationCampaign(2, "السد الأخضر", "برج بوعريريج",
                "https://images.unsplash.com/photo-1448375240586-882707db888b?w=400",
                1200000, 280000, 1200, "عاجل"),
            QuickDonationCampaign(3, "مبادرة باتنة", "باتنة",
                "https://images.unsplash.com/photo-1425913397330-cf8af2ff40a1?w=400",
                600000, 540000, 60, "عادي"),
        )
    }

    // بيانات حملات التشجير
    val campaigns = remember {
        listOf(
            Campaign(1, "حملة سطيف الخضراء", "سطيف", 500,
                "https://images.unsplash.com/photo-1542601906990-b4d3fb778b09?w=400", "جارية"),
            Campaign(2, "السد الأخضر - برج بوعريريج", "برج بوعريريج", 1200,
                "https://images.unsplash.com/photo-1448375240586-882707db888b?w=400", "مقررة"),
            Campaign(3, "تشجير تيزي وزو", "تيزي وزو", 800,
                "https://images.unsplash.com/photo-1513836279014-a89f7a76ae86?w=400", "منتهية"),
        )
    }

    // بيانات السوق
    val marketItems = remember {
        listOf(
            MarketItem(1, "جرار زراعي 70 HP", "15,000 دج/يوم",
                "https://images.unsplash.com/photo-1592417817098-8f3d6eb19675?w=400", true),
            MarketItem(2, "طماطم طازجة", "150 دج/كغ",
                "https://images.unsplash.com/photo-1595855759920-86582396756a?w=400", false),
            MarketItem(3, "زيت زيتون بكر", "1,200 دج/لتر",
                "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=400", false),
        )
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color(0xFFF5F5F0),
            topBar = { HomeTopBar(onMenuClick = onMenuClick) },
            bottomBar = {
                HomeBottomBar(
                    onMarketClick = onMarketClick,
                    onMapClick = onMapClick,
                    onOrdersClick = onOrdersClick
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                // ===== 1. البانر الترحيبي =====
                item { WelcomeBanner() }

                // ===== 2. إحصاءات سريعة =====
                item { QuickStats() }

                // ===== 3. قسم التبرع =====
                item {
                    DonationSection(
                        campaigns = donationCampaigns,
                        onSeeAll = onDonationsClick,
                        onDonateClick = { campaign ->
                            selectedDonationCampaign = campaign
                            showDonateDialog = true
                        }
                    )
                }

                // ===== 4. السوق الفلاحي =====
                item {
                    SectionHeader(
                        title = "السوق الفلاحي 🛒",
                        onSeeAll = onMarketClick
                    )
                }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(marketItems) { item ->
                            MarketCard(item = item)
                        }
                    }
                }

                // ===== 5. حملات التشجير =====
                item {
                    SectionHeader(
                        title = "حملات التشجير 🌳",
                        onSeeAll = onCampaignsClick
                    )
                }
                item {
                    LazyRow(
                        contentPadding = PaddingValues(
                            horizontal = 16.dp, vertical = 4.dp
                        ),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(campaigns) { campaign ->
                            CampaignCard(campaign = campaign)
                        }
                    }
                }
            }
        }

        // ===== نافذة التبرع السريع =====
        if (showDonateDialog && selectedDonationCampaign != null) {
            QuickDonateDialog(
                campaign = selectedDonationCampaign!!,
                onDismiss = { showDonateDialog = false },
                onConfirm = { amount ->
                    donatedAmount = amount
                    showDonateDialog = false
                    showDonationSuccess = true
                }
            )
        }

        // ===== نافذة نجاح التبرع =====
        if (showDonationSuccess && selectedDonationCampaign != null) {
            DonationSuccessDialog(
                campaignTitle = selectedDonationCampaign!!.title,
                amount = donatedAmount,
                onDismiss = { showDonationSuccess = false }
            )
        }
    }
}

// ===== نموذج بيانات حملة التبرع السريع =====
data class QuickDonationCampaign(
    val id: Int,
    val title: String,
    val wilaya: String,
    val imageUrl: String,
    val goalAmount: Int,
    val collectedAmount: Int,
    val remainingTrees: Int,
    val urgency: String
)

// ===== شريط العنوان =====
@Composable
fun HomeTopBar(onMenuClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onMenuClick) {
            Icon(Icons.Default.Menu, null, tint = Color(0xFF1B5E38))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Eco, null,
                tint = Color(0xFF1B5E38), modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Green Vision", fontWeight = FontWeight.Bold,
                fontSize = 18.sp, color = Color(0xFF1B5E38))
        }
        BadgedBox(badge = {
            Badge(containerColor = Color(0xFFD4A017)) { Text("3",
                fontSize = 10.sp, color = Color.White) }
        }) {
            Icon(Icons.Default.Notifications, null, tint = Color(0xFF1B5E38),
                modifier = Modifier.size(24.dp))
        }
    }
}

// ===== البانر الترحيبي =====
@Composable
fun WelcomeBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF0D3B1E), Color(0xFF1E5631)),
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end = androidx.compose.ui.geometry.Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
            .padding(20.dp)
    ) {
        // أيقونة شجرة شفافة في الزاوية
        Box(modifier = Modifier.align(Alignment.TopEnd).offset(x = (-8).dp, y = (-4).dp)) {
            Icon(Icons.Default.Forest, null,
                tint = Color.White.copy(0.08f), modifier = Modifier.size(100.dp))
        }
        Column {
            Text("مرحباً بك 👋",
                color = Color.White.copy(0.8f), fontSize = 13.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("الجزائر تزرع مليون شجرة 🌳",
                color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Text("شارك في حملات التشجير وساهم في حماية البيئة",
                color = Color.White.copy(0.8f), fontSize = 12.sp)
            Spacer(modifier = Modifier.height(14.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4A017)),
                shape = RoundedCornerShape(20.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)
            ) {
                Text("انضم الآن", color = Color.White,
                    fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
    }
}

// ===== إحصاءات سريعة =====
@Composable
fun QuickStats() {
    data class StatItem(val value: String, val label: String, val icon: ImageVector, val accentColor: Color)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        listOf(
            StatItem("16M", "هكتار مهددة", Icons.Default.Warning, Color(0xFFE65100)),
            StatItem("1M", "شجرة هدفنا", Icons.Default.Forest, Color(0xFF1B5E38)),
            StatItem("22%", "من العمالة", Icons.Default.People, Color(0xFF1565C0))
        ).forEach { (value, label, icon, accentColor) ->
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(0.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                brush = Brush.linearGradient(
                                    listOf(accentColor.copy(0.15f), accentColor.copy(0.05f))
                                ),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(icon, null, tint = accentColor,
                            modifier = Modifier.size(22.dp))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(value, fontWeight = FontWeight.Black,
                        fontSize = 18.sp, color = accentColor)
                    Text(label, fontSize = 10.sp, color = Color(0xFF8E8E93))
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}

// ===== قسم التبرع في الواجهة =====
@Composable
fun DonationSection(
    campaigns: List<QuickDonationCampaign>,
    onSeeAll: () -> Unit,
    onDonateClick: (QuickDonationCampaign) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
    ) {
        // عنوان القسم
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color(0xFFE8F5E9), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("💚", fontSize = 16.sp)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "تبرع وازرع شجرة",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E)
                )
            }
            Text(
                "عرض الكل ←",
                fontSize = 13.sp,
                color = Color(0xFF1B5E38),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onSeeAll() }
            )
        }

        // بطاقات التبرع الأفقية
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(campaigns) { campaign ->
                QuickDonationCard(
                    campaign = campaign,
                    onDonateClick = { onDonateClick(campaign) }
                )
            }
        }
    }
}

// ===== بطاقة التبرع السريع =====
@Composable
fun QuickDonationCard(
    campaign: QuickDonationCampaign,
    onDonateClick: () -> Unit
) {
    val progress = campaign.collectedAmount.toFloat() / campaign.goalAmount

    Card(
        modifier = Modifier.width(210.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
    ) {
        Column {
            // صورة الحملة
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(campaign.imageUrl).crossfade(true).build(),
                    contentDescription = campaign.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                )
                // شارة عاجل
                if (campaign.urgency == "عاجل") {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                            .background(Color(0xFFC62828), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("🔴 عاجل", color = Color.White,
                            fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                // الولاية
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(6.dp)
                        .background(Color.Black.copy(0.5f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 6.dp, vertical = 3.dp)
                ) {
                    Text(campaign.wilaya, color = Color.White, fontSize = 10.sp)
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                // عنوان الحملة
                Text(
                    campaign.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(10.dp))

                // شريط تقدم التمويل
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${(progress * 100).toInt()}%",
                        fontSize = 12.sp, fontWeight = FontWeight.Black,
                        color = Color(0xFF1B5E38))
                    Text("${campaign.remainingTrees} شجرة متبقية",
                        fontSize = 10.sp, color = Color(0xFF8E8E93))
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { progress.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = Color(0xFF1B5E38),
                    trackColor = Color(0xFFE8F5E9)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "${campaign.collectedAmount} / ${campaign.goalAmount} دج",
                    fontSize = 10.sp,
                    color = Color(0xFF8E8E93)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // زر التبرع
                Button(
                    onClick = onDonateClick,
                    modifier = Modifier.fillMaxWidth().height(38.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1B5E38)
                    ),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.Default.VolunteerActivism, null,
                        tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("تبرع الآن 💚",
                        color = Color.White, fontSize = 12.sp,
                        fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// ===== عنوان القسم =====
@Composable
fun SectionHeader(title: String, onSeeAll: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontWeight = FontWeight.Bold,
            fontSize = 16.sp, color = Color(0xFF1C1C1E))
        Text("عرض الكل", fontSize = 13.sp, color = Color(0xFF1B5E38),
            modifier = Modifier.clickable { onSeeAll() })
    }
}

// ===== نافذة التبرع السريع =====
@Composable
fun QuickDonateDialog(
    campaign: QuickDonationCampaign,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit
) {
    var selectedAmount by remember { mutableStateOf(0) }
    var customAmount by remember { mutableStateOf("") }
    val quickAmounts = listOf(500, 1000, 2000, 5000)
    val finalAmount = if (customAmount.isNotEmpty())
        customAmount.toIntOrNull() ?: 0 else selectedAmount
    val treesCount = finalAmount / 200

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {

                // صورة + عنوان
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(campaign.imageUrl).crossfade(true).build(),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("تبرع للحملة", fontSize = 16.sp,
                            fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                        Text(campaign.title, fontSize = 12.sp,
                            color = Color(0xFF8E8E93), maxLines = 1,
                            overflow = TextOverflow.Ellipsis)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // معادلة الأثر
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFE8F5E9), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Text("🌳 كل 200 دج = شجرة واحدة مزروعة",
                        fontSize = 13.sp, color = Color(0xFF1B5E38),
                        fontWeight = FontWeight.SemiBold)
                }

                Spacer(modifier = Modifier.height(14.dp))

                // أزرار المبالغ السريعة
                Text("اختر المبلغ:", fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold, color = Color(0xFF1C1C1E))
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    quickAmounts.forEach { amount ->
                        val isSelected = selectedAmount == amount && customAmount.isEmpty()
                        val scale = if (isSelected) 1.08f else 1f
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .graphicsLayer(scaleX = scale, scaleY = scale)
                                .background(
                                    if (isSelected) Color(0xFF1B5E38) else Color(0xFFF5F0E8),
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable {
                                    selectedAmount = amount
                                    customAmount = ""
                                }
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "$amount",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else Color(0xFF48484A)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // مبلغ مخصص
                OutlinedTextField(
                    value = customAmount,
                    onValueChange = {
                        customAmount = it
                        selectedAmount = 0
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("مبلغ مخصص (دج)") },
                    leadingIcon = {
                        Icon(Icons.Default.AttachMoney, null, tint = Color(0xFF1B5E38))
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1B5E38),
                        unfocusedBorderColor = Color(0xFFE0E0E0)
                    ),
                    singleLine = true
                )

                // حساب الأشجار — عداد فوري
                if (finalAmount > 0) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(listOf(Color(0xFFFFF8E1), Color(0xFFFFF3E0))),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("تبرعك سيموّل زراعة ",
                                fontSize = 13.sp, color = Color(0xFFE65100))
                            Text("$treesCount 🌳",
                                fontSize = 18.sp, fontWeight = FontWeight.Black,
                                color = Color(0xFFE65100))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp)
                    ) { Text("إلغاء") }
                    Button(
                        onClick = { if (finalAmount > 0) onConfirm(finalAmount) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        enabled = finalAmount > 0,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1B5E38)
                        )
                    ) {
                        Text("تبرع 💚", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// ===== نافذة نجاح التبرع =====
@Composable
fun DonationSuccessDialog(
    campaignTitle: String,
    amount: Int,
    onDismiss: () -> Unit
) {
    val treesCount = amount / 200

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFFE8F5E9), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("💚", fontSize = 36.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("شكراً على تبرعك!",
                    fontSize = 20.sp, fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B5E38))
                Spacer(modifier = Modifier.height(6.dp))
                Text("$amount دج",
                    fontSize = 28.sp, fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E))
                Text(campaignTitle, fontSize = 12.sp, color = Color(0xFF8E8E93))
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFE8F5E9), RoundedCornerShape(14.dp))
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("ستُزرع بفضلك", fontSize = 13.sp, color = Color(0xFF48484A))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("$treesCount 🌳",
                            fontSize = 34.sp, fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E38))
                        Text("شجرة في الجزائر",
                            fontSize = 13.sp, color = Color(0xFF48484A))
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1B5E38)
                    )
                ) {
                    Text("ممتاز! 🌿", color = Color.White,
                        fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// ===== بطاقة حملة التشجير =====
@Composable
fun CampaignCard(campaign: Campaign) {
    val statusColor = when (campaign.status) {
        "جارية" -> Color(0xFF2E7D52)
        "مقررة" -> Color(0xFF1565C0)
        else -> Color(0xFF757575)
    }
    Card(
        modifier = Modifier.width(200.dp).height(190.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(campaign.imageUrl).crossfade(true).build(),
                contentDescription = campaign.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier.align(Alignment.TopStart).padding(8.dp)
                    .background(statusColor, RoundedCornerShape(10.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(campaign.status, color = Color.White,
                    fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter)
                    .background(Brush.verticalGradient(
                        listOf(Color.Transparent, Color.Black.copy(0.85f))))
                    .padding(12.dp)
            ) {
                Column {
                    Text(campaign.title, color = Color.White,
                        fontSize = 13.sp, fontWeight = FontWeight.Bold,
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Place, null,
                            tint = Color(0xFFC8E6C9), modifier = Modifier.size(12.dp))
                        Text(" ${campaign.location}",
                            color = Color(0xFFC8E6C9), fontSize = 11.sp)
                        Spacer(modifier = Modifier.weight(1f))
                        Icon(Icons.Default.Forest, null,
                            tint = Color(0xFFC8E6C9), modifier = Modifier.size(12.dp))
                        Text(" ${campaign.treesCount}",
                            color = Color(0xFFC8E6C9), fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

// ===== بطاقة السوق =====
@Composable
fun MarketCard(item: MarketItem) {
    Card(
        modifier = Modifier.width(160.dp).height(200.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(120.dp)) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(item.imageUrl).crossfade(true).build(),
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                )
                Box(
                    modifier = Modifier.align(Alignment.TopEnd).padding(6.dp)
                        .background(
                            if (item.isRent) Color(0xFF1B5E38) else Color(0xFFE8F5E9),
                            RoundedCornerShape(6.dp))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(if (item.isRent) "للإيجار" else "للبيع",
                        color = if (item.isRent) Color.White else Color(0xFF1B5E38),
                        fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(item.title, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E), maxLines = 1,
                    overflow = TextOverflow.Ellipsis)
                Spacer(modifier = Modifier.height(4.dp))
                Text(item.price, fontSize = 12.sp,
                    color = Color(0xFF1B5E38), fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

// ===== شريط التنقل السفلي =====
@Composable
fun HomeBottomBar(
    onMarketClick: () -> Unit,
    onMapClick: () -> Unit,
    onOrdersClick: () -> Unit
) {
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
                Triple("الرئيسية", Icons.Default.Home, true),
                Triple("السوق", Icons.Default.Store, false),
                Triple("الخريطة", Icons.Default.Map, false),
                Triple("الطلبيات", Icons.Default.Person, false)
            ).forEachIndexed { index, (label, icon, isSelected) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable {
                            when (index) {
                                1 -> onMarketClick()
                                2 -> onMapClick()
                                3 -> onOrdersClick()
                            }
                        }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .width(56.dp).height(32.dp)
                                .background(Color(0xFFE2F6EC), RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, null, tint = Color(0xFF1B5E38),
                                modifier = Modifier.size(20.dp))
                        }
                    } else {
                        Icon(icon, null, tint = Color(0xFF8E8E93),
                            modifier = Modifier.size(22.dp))
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(label,
                        color = if (isSelected) Color(0xFF1B5E38) else Color(0xFF8E8E93),
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                }
            }
        }
    }
}
