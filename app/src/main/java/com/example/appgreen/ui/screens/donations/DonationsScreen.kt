package com.example.appgreen.ui.screens.donations

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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

// ===== نماذج البيانات =====
data class CampaignNeed(
    val id: Int,
    val title: String,
    val icon: ImageVector,
    val totalNeeded: Int,
    val available: Int,
    val unit: String
)

data class DonationCampaign(
    val id: Int,
    val title: String,
    val wilaya: String,
    val imageUrl: String,
    val startDate: String,
    val endDate: String,
    // التمويل
    val goalAmount: Int,
    val collectedAmount: Int,
    val donorsCount: Int,
    // الأشجار
    val totalTrees: Int,
    val remainingTrees: Int,
    // الاحتياجات
    val needs: List<CampaignNeed>,
    val urgency: String // "عاجل" | "عادي"
)

@Composable
fun DonationsScreen(onBackClick: () -> Unit = {}) {
    var selectedCampaign by remember { mutableStateOf<DonationCampaign?>(null) }
    var showDonateDialog by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }
    var donatedCampaign by remember { mutableStateOf<DonationCampaign?>(null) }
    var donatedAmount by remember { mutableStateOf(0) }

    val campaigns = remember {
        listOf(
            DonationCampaign(
                id = 1,
                title = "حملة سطيف الخضراء",
                wilaya = "سطيف",
                imageUrl = "https://images.unsplash.com/photo-1542601906990-b4d3fb778b09?w=400",
                startDate = "01/06/2025",
                endDate = "30/06/2025",
                goalAmount = 500000,
                collectedAmount = 320000,
                donorsCount = 84,
                totalTrees = 500,
                remainingTrees = 180,
                urgency = "عاجل",
                needs = listOf(
                    CampaignNeed(1, "زراعة الأشجار", Icons.Default.Forest, 30, 8, "عامل"),
                    CampaignNeed(2, "سقي وريّ", Icons.Default.Water, 20, 5, "عامل"),
                    CampaignNeed(3, "نقل الشتلات", Icons.Default.LocalShipping, 15, 5, "عامل"),
                    CampaignNeed(4, "توثيق ومتابعة", Icons.Default.CameraAlt, 10, 4, "عامل"),
                    CampaignNeed(5, "إعاشة المتطوعين", Icons.Default.Restaurant, 5, 5, "عامل"),
                )
            ),
            DonationCampaign(
                id = 2,
                title = "السد الأخضر - برج بوعريريج",
                wilaya = "برج بوعريريج",
                imageUrl = "https://images.unsplash.com/photo-1448375240586-882707db888b?w=400",
                startDate = "15/07/2025",
                endDate = "15/08/2025",
                goalAmount = 1200000,
                collectedAmount = 280000,
                donorsCount = 42,
                totalTrees = 1200,
                remainingTrees = 1200,
                urgency = "عاجل",
                needs = listOf(
                    CampaignNeed(1, "زراعة الأشجار", Icons.Default.Forest, 60, 42, "عامل"),
                    CampaignNeed(2, "سقي وريّ", Icons.Default.Water, 40, 28, "عامل"),
                    CampaignNeed(3, "نقل الشتلات", Icons.Default.LocalShipping, 25, 17, "عامل"),
                    CampaignNeed(4, "توثيق ومتابعة", Icons.Default.CameraAlt, 15, 11, "عامل"),
                    CampaignNeed(5, "إعاشة المتطوعين", Icons.Default.Restaurant, 10, 10, "عامل"),
                )
            ),
            DonationCampaign(
                id = 3,
                title = "مبادرة باتنة الخضراء",
                wilaya = "باتنة",
                imageUrl = "https://images.unsplash.com/photo-1425913397330-cf8af2ff40a1?w=400",
                startDate = "10/06/2025",
                endDate = "10/07/2025",
                goalAmount = 600000,
                collectedAmount = 540000,
                donorsCount = 130,
                totalTrees = 600,
                remainingTrees = 60,
                urgency = "عادي",
                needs = listOf(
                    CampaignNeed(1, "زراعة الأشجار", Icons.Default.Forest, 35, 3, "عامل"),
                    CampaignNeed(2, "سقي وريّ", Icons.Default.Water, 25, 2, "عامل"),
                    CampaignNeed(3, "نقل الشتلات", Icons.Default.LocalShipping, 20, 1, "عامل"),
                    CampaignNeed(4, "توثيق ومتابعة", Icons.Default.CameraAlt, 10, 0, "عامل"),
                )
            ),
        )
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color(0xFFF5F5F0),
            topBar = { DonationsTopBar(onBackClick = onBackClick) }
        ) { padding ->

            if (selectedCampaign == null) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    // ===== بانر التبرع =====
                    item { DonationBanner() }

                    // ===== إحصاءات عامة =====
                    item { DonationGlobalStats(campaigns) }

                    // ===== عنوان الحملات =====
                    item {
                        Text(
                            "حملات تحتاج دعمك",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1C1C1E),
                            modifier = Modifier.padding(
                                horizontal = 16.dp, vertical = 8.dp
                            )
                        )
                    }

                    // ===== بطاقات الحملات =====
                    items(campaigns) { campaign ->
                        DonationCampaignCard(
                            campaign = campaign,
                            onDetailsClick = { selectedCampaign = campaign },
                            onDonateClick = {
                                donatedCampaign = campaign
                                showDonateDialog = true
                            }
                        )
                    }
                }
            } else {
                // ===== تفاصيل حملة التبرع =====
                CampaignDonationDetail(
                    campaign = selectedCampaign!!,
                    onBackClick = { selectedCampaign = null },
                    onDonateClick = {
                        donatedCampaign = selectedCampaign
                        showDonateDialog = true
                    }
                )
            }
        }

        // ===== نافذة التبرع =====
        if (showDonateDialog && donatedCampaign != null) {
            DonateDialog(
                campaign = donatedCampaign!!,
                onDismiss = { showDonateDialog = false },
                onConfirm = { amount ->
                    donatedAmount = amount
                    showDonateDialog = false
                    showSuccessDialog = true
                }
            )
        }

        // ===== نافذة النجاح =====
        if (showSuccessDialog && donatedCampaign != null) {
            DonationSuccessDialog(
                campaign = donatedCampaign!!,
                amount = donatedAmount,
                onDismiss = { showSuccessDialog = false }
            )
        }
    }
}

// ===== شريط العنوان =====
@Composable
fun DonationsTopBar(onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .statusBarsPadding()
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color(0xFF1B5E38))
        }
        Text(
            "التبرعات",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E38),
            modifier = Modifier.weight(1f)
        )
        Icon(
            Icons.Default.VolunteerActivism,
            null,
            tint = Color(0xFF1B5E38),
            modifier = Modifier.padding(end = 12.dp).size(24.dp)
        )
    }
}

// ===== بانر التبرع =====
@Composable
fun DonationBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFF1B5E38), Color(0xFF2E7D52))
                )
            )
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("تبرعك يزرع شجرة 🌳",
                    color = Color.White, fontSize = 18.sp,
                    fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Text("كل 200 دج تموّل زراعة شجرة واحدة\nمع إثبات الأثر الكامل",
                    color = Color.White.copy(0.85f), fontSize = 12.sp,
                    lineHeight = 18.sp)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(Color.White.copy(0.15f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Forest, null,
                    tint = Color.White, modifier = Modifier.size(36.dp))
            }
        }
    }
}

// ===== إحصاءات عامة =====
@Composable
fun DonationGlobalStats(campaigns: List<DonationCampaign>) {
    val totalCollected = remember(campaigns) { campaigns.sumOf { it.collectedAmount } }
    val totalDonors = remember(campaigns) { campaigns.sumOf { it.donorsCount } }
    val totalTreesFunded = remember(totalCollected) { totalCollected / 200 }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        listOf(
            Triple("${totalCollected / 1000}k دج", "مجموع التبرعات", Icons.Default.AttachMoney),
            Triple("$totalDonors", "متبرع", Icons.Default.People),
            Triple("$totalTreesFunded", "شجرة ممولة", Icons.Default.Forest)
        ).forEach { (value, label, icon) ->
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(icon, null, tint = Color(0xFF1B5E38),
                        modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(value, fontSize = 15.sp,
                        fontWeight = FontWeight.Bold, color = Color(0xFF1B5E38))
                    Text(label, fontSize = 10.sp, color = Color(0xFF8E8E93))
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
}

// ===== بطاقة حملة التبرع =====
@Composable
fun DonationCampaignCard(
    campaign: DonationCampaign,
    onDetailsClick: () -> Unit,
    onDonateClick: () -> Unit
) {
    val progress = campaign.collectedAmount.toFloat() / campaign.goalAmount
    val remainingAmount = campaign.goalAmount - campaign.collectedAmount

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
    ) {
        Column {
            // صورة الحملة
            Box(
                modifier = Modifier.fillMaxWidth().height(160.dp)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(campaign.imageUrl).crossfade(true).build(),
                    contentDescription = campaign.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
                )
                // شارة العاجل — تصميم نابض
                if (campaign.urgency == "عاجل") {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp)
                            .background(Color(0xFFB71C1C), RoundedCornerShape(10.dp))
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, null,
                                tint = Color.White, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("عاجل", color = Color.White,
                                fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                // الولاية
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .background(Color.Black.copy(0.5f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Place, null,
                            tint = Color.White, modifier = Modifier.size(12.dp))
                        Text(" ${campaign.wilaya}", color = Color.White, fontSize = 11.sp)
                    }
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                // العنوان
                Text(campaign.title, fontSize = 16.sp,
                    fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CalendarToday, null,
                        tint = Color(0xFF8E8E93), modifier = Modifier.size(12.dp))
                    Text(" ${campaign.startDate} ← ${campaign.endDate}",
                        fontSize = 11.sp, color = Color(0xFF8E8E93))
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ===== شريط تقدم التمويل بتدرج =====
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("التمويل", fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold, color = Color(0xFF1C1C1E))
                    Text(
                        "${(progress * 100).toInt()}%",
                        fontSize = 15.sp, fontWeight = FontWeight.Black,
                        color = Color(0xFF1B5E38)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { progress.coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(10.dp)
                        .clip(RoundedCornerShape(5.dp)),
                    color = Color(0xFF1B5E38),
                    trackColor = Color(0xFFE8F5E9)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${campaign.collectedAmount} دج",
                        fontSize = 13.sp, fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E38))
                    Text("الهدف: ${campaign.goalAmount} دج",
                        fontSize = 12.sp, color = Color(0xFF8E8E93))
                }

                Spacer(modifier = Modifier.height(14.dp))

                // ===== إحصاءات الأشجار والمتبرعين =====
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // الأشجار المتبقية
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(Color(0xFFE8F5E9), RoundedCornerShape(12.dp))
                            .padding(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Forest, null,
                                tint = Color(0xFF1B5E38), modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text("${campaign.remainingTrees}",
                                    fontSize = 14.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B5E38))
                                Text("شجرة متبقية", fontSize = 10.sp,
                                    color = Color(0xFF48484A))
                            }
                        }
                    }
                    // المتبرعون
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(Color(0xFFF3E5F5), RoundedCornerShape(12.dp))
                            .padding(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.People, null,
                                tint = Color(0xFF6A1B9A), modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text("${campaign.donorsCount}",
                                    fontSize = 14.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFF6A1B9A))
                                Text("متبرع", fontSize = 10.sp,
                                    color = Color(0xFF48484A))
                            }
                        }
                    }
                    // المبلغ المتبقي
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(Color(0xFFFFF3E0), RoundedCornerShape(12.dp))
                            .padding(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AttachMoney, null,
                                tint = Color(0xFFE65100), modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text("${remainingAmount / 1000}k",
                                    fontSize = 14.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFFE65100))
                                Text("دج متبقي", fontSize = 10.sp,
                                    color = Color(0xFF48484A))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // ===== احتياجات العمال =====
                Text("الاحتياجات المتبقية",
                    fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1C1C1E))
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(campaign.needs.filter { it.available > 0 }) { need ->
                        NeedChip(need = need)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ===== أزرار =====
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = onDetailsClick,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color(0xFF1B5E38)
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, Color(0xFF1B5E38)
                        )
                    ) {
                        Text("التفاصيل", fontSize = 13.sp)
                    }
                    Button(
                        onClick = onDonateClick,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1B5E38)
                        )
                    ) {
                        Icon(Icons.Default.VolunteerActivism, null,
                            tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("تبرع الآن", color = Color.White, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

// ===== شريحة الاحتياج =====
@Composable
fun NeedChip(need: CampaignNeed) {
    Box(
        modifier = Modifier
            .background(Color(0xFFF0F0F0), RoundedCornerShape(20.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(need.icon, null,
                tint = Color(0xFF1B5E38), modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("${need.available} ${need.unit}",
                fontSize = 11.sp, fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E38))
            Spacer(modifier = Modifier.width(3.dp))
            Text(need.title, fontSize = 11.sp, color = Color(0xFF48484A))
        }
    }
}

// ===== صفحة تفاصيل حملة التبرع =====
@Composable
fun CampaignDonationDetail(
    campaign: DonationCampaign,
    onBackClick: () -> Unit,
    onDonateClick: () -> Unit
) {
    val progress = campaign.collectedAmount.toFloat() / campaign.goalAmount

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F0)),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            // صورة الحملة
            item {
                Box(modifier = Modifier.fillMaxWidth().height(240.dp)) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(campaign.imageUrl).crossfade(true).build(),
                        contentDescription = campaign.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier.fillMaxSize()
                            .background(Brush.verticalGradient(
                                listOf(Color.Black.copy(0.4f),
                                    Color.Transparent, Color.Black.copy(0.6f))
                            ))
                    )
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.padding(12.dp).statusBarsPadding()
                            .background(Color.Black.copy(0.3f), CircleShape).size(40.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null,
                            tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    Column(
                        modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
                    ) {
                        Text(campaign.title, color = Color.White,
                            fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Place, null,
                                tint = Color(0xFFC8E6C9), modifier = Modifier.size(13.dp))
                            Text(" ${campaign.wilaya}", color = Color(0xFFC8E6C9),
                                fontSize = 12.sp)
                        }
                    }
                }
            }

            // تقدم التمويل
            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("تقدم التمويل", fontSize = 15.sp,
                                fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                            Text("${(progress * 100).toInt()}%",
                                fontSize = 15.sp, fontWeight = FontWeight.Bold,
                                color = Color(0xFF1B5E38))
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { progress.coerceIn(0f, 1f) },
                            modifier = Modifier.fillMaxWidth().height(10.dp)
                                .clip(RoundedCornerShape(5.dp)),
                            color = Color(0xFF1B5E38),
                            trackColor = Color(0xFFE8F5E9)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text("${campaign.collectedAmount} دج",
                                    fontSize = 16.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B5E38))
                                Text("تم جمعه", fontSize = 11.sp, color = Color(0xFF8E8E93))
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("${campaign.donorsCount}",
                                    fontSize = 16.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFF6A1B9A))
                                Text("متبرع", fontSize = 11.sp, color = Color(0xFF8E8E93))
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("${campaign.goalAmount} دج",
                                    fontSize = 16.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1C1C1E))
                                Text("الهدف", fontSize = 11.sp, color = Color(0xFF8E8E93))
                            }
                        }
                    }
                }
            }

            // إحصاءات الأشجار
            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("إحصاءات الأشجار", fontSize = 15.sp,
                            fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            TreeStatBox("${campaign.totalTrees}", "إجمالي الأشجار",
                                Color(0xFF1B5E38), modifier = Modifier.weight(1f))
                            TreeStatBox("${campaign.totalTrees - campaign.remainingTrees}",
                                "تم زراعتها", Color(0xFF1565C0),
                                modifier = Modifier.weight(1f))
                            TreeStatBox("${campaign.remainingTrees}", "متبقية",
                                Color(0xFFE65100), modifier = Modifier.weight(1f))
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        // حساب الأثر
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFE8F5E9), RoundedCornerShape(10.dp))
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Lightbulb, null,
                                    tint = Color(0xFF1B5E38), modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("200 دج = 🌳 شجرة واحدة مزروعة ومتابعة",
                                    fontSize = 13.sp, color = Color(0xFF1B5E38),
                                    fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }

            // احتياجات العمال التفصيلية
            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("الاحتياجات التفصيلية", fontSize = 15.sp,
                            fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("هذه الحملة تحتاج إلى:",
                            fontSize = 12.sp, color = Color(0xFF8E8E93))
                        Spacer(modifier = Modifier.height(12.dp))
                        campaign.needs.forEach { need ->
                            DetailedNeedRow(need = need)
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
        }

        // زر التبرع
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White)
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            Button(
                onClick = onDonateClick,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38))
            ) {
                Icon(Icons.Default.VolunteerActivism, null,
                    tint = Color.White, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("تبرع لهذه الحملة",
                    color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun TreeStatBox(value: String, label: String, color: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(color.copy(0.1f), RoundedCornerShape(10.dp))
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = color)
            Text(label, fontSize = 10.sp, color = Color(0xFF48484A))
        }
    }
}

@Composable
fun DetailedNeedRow(need: CampaignNeed) {
    val isFull = need.available == 0
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(
                    if (isFull) Color(0xFFEEEEEE) else Color(0xFFE8F5E9),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(need.icon, null,
                tint = if (isFull) Color(0xFF9E9E9E) else Color(0xFF1B5E38),
                modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(need.title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                color = if (isFull) Color(0xFF9E9E9E) else Color(0xFF1C1C1E))
            LinearProgressIndicator(
                progress = {
                    (need.totalNeeded - need.available).toFloat() / need.totalNeeded
                },
                modifier = Modifier.fillMaxWidth().height(5.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = if (isFull) Color(0xFF9E9E9E) else Color(0xFF1B5E38),
                trackColor = Color(0xFFE0E0E0)
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Box(
            modifier = Modifier
                .background(
                    if (isFull) Color(0xFFEEEEEE) else Color(0xFF1B5E38).copy(0.1f),
                    RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                if (isFull) "مكتمل" else "${need.available} متبقٍ",
                fontSize = 11.sp, fontWeight = FontWeight.Bold,
                color = if (isFull) Color(0xFF9E9E9E) else Color(0xFF1B5E38)
            )
        }
    }
}

// ===== نافذة التبرع =====
@Composable
fun DonateDialog(
    campaign: DonationCampaign,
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
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("تبرع للحملة", fontSize = 18.sp,
                    fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                Spacer(modifier = Modifier.height(4.dp))
                Text(campaign.title, fontSize = 13.sp, color = Color(0xFF8E8E93))

                Spacer(modifier = Modifier.height(16.dp))

                // أزرار المبالغ السريعة
                Text("اختر المبلغ:", fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold, color = Color(0xFF1C1C1E))
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    quickAmounts.forEach { amount ->
                        val isSelected = selectedAmount == amount && customAmount.isEmpty()
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    if (isSelected) Color(0xFF1B5E38) else Color(0xFFF0F0F0),
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable {
                                    selectedAmount = amount
                                    customAmount = ""
                                }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("$amount",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else Color(0xFF48484A))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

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

                // حساب الأثر
                if (finalAmount > 0) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFE8F5E9), RoundedCornerShape(12.dp))
                            .padding(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("تبرعك سيموّل زراعة ",
                                fontSize = 13.sp, color = Color(0xFF1B5E38))
                            Text("$treesCount 🌳",
                                fontSize = 16.sp, fontWeight = FontWeight.Bold,
                                color = Color(0xFF1B5E38))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("إلغاء") }
                    Button(
                        onClick = { if (finalAmount > 0) onConfirm(finalAmount) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        enabled = finalAmount > 0,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1B5E38)
                        )
                    ) { Text("تأكيد التبرع", color = Color.White, fontSize = 13.sp) }
                }
            }
        }
    }
}

// ===== نافذة نجاح التبرع =====
@Composable
fun DonationSuccessDialog(
    campaign: DonationCampaign,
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
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFFE8F5E9), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.VolunteerActivism, null,
                        tint = Color(0xFF1B5E38), modifier = Modifier.size(44.dp))
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("شكراً على تبرعك! 💚",
                    fontSize = 20.sp, fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B5E38))
                Spacer(modifier = Modifier.height(8.dp))
                Text("$amount دج",
                    fontSize = 28.sp, fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E))
                Spacer(modifier = Modifier.height(4.dp))
                Text("لحملة: ${campaign.title}",
                    fontSize = 13.sp, color = Color(0xFF8E8E93))
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFE8F5E9), RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("تبرعك سيموّل زراعة",
                            fontSize = 13.sp, color = Color(0xFF48484A))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("$treesCount 🌳",
                            fontSize = 32.sp, fontWeight = FontWeight.Bold,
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
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38))
                ) {
                    Text("ممتاز! 🌿", color = Color.White,
                        fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
