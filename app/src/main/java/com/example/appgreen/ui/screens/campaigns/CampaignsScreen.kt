package com.example.appgreen.ui.screens.campaigns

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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
data class VolunteerRole(
    val id: Int,
    val title: String,
    val icon: ImageVector,
    val totalNeeded: Int,
    val registered: Int
)

data class TreeCampaign(
    val id: Int,
    val title: String,
    val wilaya: String,
    val imageUrl: String,
    val status: String,
    val startDate: String,
    val endDate: String,
    // إحصاءات الأشجار
    val totalTrees: Int,
    val plantedTrees: Int,
    // إحصاءات المتطوعين
    val totalVolunteers: Int,
    val registeredVolunteers: Int,
    // أدوار التطوع
    val volunteerRoles: List<VolunteerRole>,
    // نسبة البقاء
    val survivalRate: Float
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampaignsScreen(
    onBackClick: () -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf("الكل") }
    var selectedCampaign by remember { mutableStateOf<TreeCampaign?>(null) }
    var showJoinDialog by remember { mutableStateOf(false) }
    var joinedCampaign by remember { mutableStateOf<TreeCampaign?>(null) }

    val filters = listOf("الكل", "جارية", "مقررة", "منتهية")
    // الألوان المخصصة للفلاتر
    val filterColors = mapOf(
        "الكل" to Color(0xFF1B5E38),
        "جارية" to Color(0xFF2E7D52),
        "مقررة" to Color(0xFF1565C0),
        "منتهية" to Color(0xFF757575)
    )

    val campaigns = listOf(
        TreeCampaign(
            id = 1,
            title = "حملة سطيف الخضراء",
            wilaya = "سطيف",
            imageUrl = "https://images.unsplash.com/photo-1542601906990-b4d3fb778b09?w=400",
            status = "جارية",
            startDate = "01/06/2025",
            endDate = "30/06/2025",
            totalTrees = 500,
            plantedTrees = 320,
            totalVolunteers = 80,
            registeredVolunteers = 53,
            survivalRate = 87f,
            volunteerRoles = listOf(
                VolunteerRole(1, "زراعة الأشجار", Icons.Default.Forest, 30, 22),
                VolunteerRole(2, "سقي وريّ", Icons.Default.Water, 20, 15),
                VolunteerRole(3, "نقل وتوزيع الشتلات", Icons.Default.LocalShipping, 15, 10),
                VolunteerRole(4, "توثيق ومتابعة", Icons.Default.CameraAlt, 10, 6),
                VolunteerRole(5, "إعداد الطعام للمتطوعين", Icons.Default.Restaurant, 5, 0),
            )
        ),
        TreeCampaign(
            id = 2,
            title = "السد الأخضر - برج بوعريريج",
            wilaya = "برج بوعريريج",
            imageUrl = "https://images.unsplash.com/photo-1448375240586-882707db888b?w=400",
            status = "مقررة",
            startDate = "15/07/2025",
            endDate = "15/08/2025",
            totalTrees = 1200,
            plantedTrees = 0,
            totalVolunteers = 150,
            registeredVolunteers = 42,
            survivalRate = 0f,
            volunteerRoles = listOf(
                VolunteerRole(1, "زراعة الأشجار", Icons.Default.Forest, 60, 18),
                VolunteerRole(2, "سقي وريّ", Icons.Default.Water, 40, 12),
                VolunteerRole(3, "نقل وتوزيع الشتلات", Icons.Default.LocalShipping, 25, 8),
                VolunteerRole(4, "توثيق ومتابعة", Icons.Default.CameraAlt, 15, 4),
                VolunteerRole(5, "إعداد الطعام للمتطوعين", Icons.Default.Restaurant, 10, 0),
            )
        ),
        TreeCampaign(
            id = 3,
            title = "تشجير تيزي وزو",
            wilaya = "تيزي وزو",
            imageUrl = "https://images.unsplash.com/photo-1513836279014-a89f7a76ae86?w=400",
            status = "منتهية",
            startDate = "01/03/2025",
            endDate = "31/03/2025",
            totalTrees = 800,
            plantedTrees = 800,
            totalVolunteers = 100,
            registeredVolunteers = 100,
            survivalRate = 92f,
            volunteerRoles = listOf(
                VolunteerRole(1, "زراعة الأشجار", Icons.Default.Forest, 40, 40),
                VolunteerRole(2, "سقي وريّ", Icons.Default.Water, 30, 30),
                VolunteerRole(3, "نقل وتوزيع الشتلات", Icons.Default.LocalShipping, 20, 20),
                VolunteerRole(4, "توثيق ومتابعة", Icons.Default.CameraAlt, 10, 10),
            )
        ),
        TreeCampaign(
            id = 4,
            title = "مبادرة باتنة الخضراء",
            wilaya = "باتنة",
            imageUrl = "https://images.unsplash.com/photo-1425913397330-cf8af2ff40a1?w=400",
            status = "جارية",
            startDate = "10/06/2025",
            endDate = "10/07/2025",
            totalTrees = 600,
            plantedTrees = 180,
            totalVolunteers = 90,
            registeredVolunteers = 34,
            survivalRate = 78f,
            volunteerRoles = listOf(
                VolunteerRole(1, "زراعة الأشجار", Icons.Default.Forest, 35, 15),
                VolunteerRole(2, "سقي وريّ", Icons.Default.Water, 25, 10),
                VolunteerRole(3, "نقل وتوزيع الشتلات", Icons.Default.LocalShipping, 20, 7),
                VolunteerRole(4, "توثيق ومتابعة", Icons.Default.CameraAlt, 10, 2),
            )
        ),
    )

    val filteredCampaigns = if (selectedFilter == "الكل") campaigns
    else campaigns.filter { it.status == selectedFilter }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color(0xFFF5F5F0),
            topBar = { CampaignsTopBar(onBackClick = onBackClick) }
        ) { padding ->

            if (selectedCampaign == null) {
                // قائمة الحملات
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    // إحصاءات عامة
                    item { GlobalStatsSection(campaigns) }

                    // فلتر الحالة
                    item {
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(filters) { filter ->
                                val isSelected = selectedFilter == filter
                                val color = filterColors[filter] ?: Color(0xFF1B5E38)
                                Box(
                                    modifier = Modifier
                                        .background(
                                            if (isSelected) color else Color.White,
                                            RoundedCornerShape(20.dp)
                                        )
                                        .clickable { selectedFilter = filter }
                                        .padding(horizontal = 16.dp, vertical = 8.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        if (filter != "الكل") {
                                            Box(
                                                modifier = Modifier
                                                    .size(8.dp)
                                                    .background(
                                                        if (isSelected) Color.White else color,
                                                        CircleShape
                                                    )
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                        }
                                        Text(
                                            filter,
                                            color = if (isSelected) Color.White else Color(0xFF48484A),
                                            fontSize = 13.sp,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // بطاقات الحملات
                    items(filteredCampaigns) { campaign ->
                        CampaignCard(
                            campaign = campaign,
                            onClick = { selectedCampaign = campaign }
                        )
                    }
                }
            } else {
                // تفاصيل الحملة
                CampaignDetailScreen(
                    campaign = selectedCampaign!!,
                    onBackClick = { selectedCampaign = null },
                    onJoinClick = {
                        joinedCampaign = selectedCampaign
                        showJoinDialog = true
                    }
                )
            }
        }

        // نافذة التطوع
        if (showJoinDialog && joinedCampaign != null) {
            JoinCampaignDialog(
                campaign = joinedCampaign!!,
                onDismiss = { showJoinDialog = false }
            )
        }
    }
}

// ===== شريط العنوان =====
@Composable
fun CampaignsTopBar(onBackClick: () -> Unit) {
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
            "حملات التشجير",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E38),
            modifier = Modifier.weight(1f)
        )
        IconButton(onClick = {}) {
            Icon(Icons.Default.Add, null, tint = Color(0xFF1B5E38))
        }
    }
}

// ===== إحصاءات عامة =====
@Composable
fun GlobalStatsSection(campaigns: List<TreeCampaign>) {
    val totalTrees = campaigns.sumOf { it.totalTrees }
    val plantedTrees = campaigns.sumOf { it.plantedTrees }
    val totalVolunteers = campaigns.sumOf { it.registeredVolunteers }
    val activeCampaigns = campaigns.count { it.status == "جارية" }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("الإحصاءات العامة",
            fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            GlobalStatCard("$plantedTrees", "شجرة مزروعة", Icons.Default.Forest,
                Color(0xFF1B5E38), modifier = Modifier.weight(1f))
            GlobalStatCard("$totalVolunteers", "متطوع نشط", Icons.Default.People,
                Color(0xFF1565C0), modifier = Modifier.weight(1f))
            GlobalStatCard("$activeCampaigns", "حملة جارية", Icons.Default.Campaign,
                Color(0xFFE65100), modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun GlobalStatCard(
    value: String,
    label: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(color.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = color)
            Text(label, fontSize = 10.sp, color = Color(0xFF8E8E93))
        }
    }
}

// ===== بطاقة الحملة =====
@Composable
fun CampaignCard(campaign: TreeCampaign, onClick: () -> Unit) {
    val statusColor = when (campaign.status) {
        "جارية" -> Color(0xFF1B5E38)
        "مقررة" -> Color(0xFF1565C0)
        else -> Color(0xFF757575)
    }

    val remainingTrees = campaign.totalTrees - campaign.plantedTrees
    val remainingVolunteers = campaign.totalVolunteers - campaign.registeredVolunteers
    val treesProgress = if (campaign.totalTrees > 0)
        campaign.plantedTrees.toFloat() / campaign.totalTrees else 0f
    val volunteersProgress = if (campaign.totalVolunteers > 0)
        campaign.registeredVolunteers.toFloat() / campaign.totalVolunteers else 0f
    val treesPercent = (treesProgress * 100).toInt()
    val volunteersPercent = (volunteersProgress * 100).toInt()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
    ) {
        Column {
            // صورة الحملة — أكبر الآن (نصف البطاقة)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(campaign.imageUrl).crossfade(true).build(),
                    contentDescription = campaign.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
                )
                // تدرج سفلي أقوى
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(0.8f)))
                        )
                )
                // شارة الحالة
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .background(statusColor, RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(campaign.status, color = Color.White,
                        fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                // العنوان والولاية على الصورة
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                ) {
                    Text(campaign.title, color = Color.White,
                        fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Place, null,
                            tint = Color(0xFFC8E6C9), modifier = Modifier.size(13.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(campaign.wilaya, color = Color(0xFFC8E6C9), fontSize = 12.sp)
                    }
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                // التاريخ
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CalendarToday, null,
                        tint = Color(0xFF8E8E93), modifier = Modifier.size(13.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("${campaign.startDate} ← ${campaign.endDate}",
                        fontSize = 12.sp, color = Color(0xFF8E8E93))
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ===== إحصاءات الأشجار =====
                StatProgressRow(
                    icon = Icons.Default.Forest,
                    iconColor = Color(0xFF1B5E38),
                    label = "الأشجار",
                    current = campaign.plantedTrees,
                    total = campaign.totalTrees,
                    remaining = remainingTrees,
                    remainingLabel = "شجرة متبقية",
                    progress = treesProgress,
                    progressColor = Color(0xFF1B5E38),
                    percent = treesPercent
                )

                Spacer(modifier = Modifier.height(12.dp))

                // ===== إحصاءات المتطوعين =====
                StatProgressRow(
                    icon = Icons.Default.People,
                    iconColor = Color(0xFF1565C0),
                    label = "المتطوعون",
                    current = campaign.registeredVolunteers,
                    total = campaign.totalVolunteers,
                    remaining = remainingVolunteers,
                    remainingLabel = "مكان متبقٍ",
                    progress = volunteersProgress,
                    progressColor = Color(0xFF1565C0),
                    percent = volunteersPercent
                )

                if (campaign.status != "منتهية") {
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            "عرض التفاصيل والتطوع ←",
                            fontSize = 13.sp,
                            color = Color(0xFF1B5E38),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// ===== صف التقدم =====
@Composable
fun StatProgressRow(
    icon: ImageVector,
    iconColor: Color,
    label: String,
    current: Int,
    total: Int,
    remaining: Int,
    remainingLabel: String,
    progress: Float,
    progressColor: Color,
    percent: Int = 0
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = iconColor, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(5.dp))
                Text(label, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1C1C1E))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                // النسبة المئوية كبير
                Text("$percent%", fontSize = 15.sp, fontWeight = FontWeight.Black, color = iconColor)
                Spacer(modifier = Modifier.width(8.dp))
                // شارة المتبقي
                if (remaining > 0) {
                    Box(
                        modifier = Modifier
                            .background(iconColor.copy(0.1f), RoundedCornerShape(8.dp))
                            .padding(horizontal = 7.dp, vertical = 3.dp)
                    ) {
                        Text("$remaining $remainingLabel",
                            fontSize = 10.sp, color = iconColor, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFE8F5E9), RoundedCornerShape(8.dp))
                            .padding(horizontal = 7.dp, vertical = 3.dp)
                    ) {
                        Text("مكتمل ✓", fontSize = 10.sp,
                            color = Color(0xFF1B5E38), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)),
            color = progressColor,
            trackColor = progressColor.copy(alpha = 0.15f)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text("$current / $total", fontSize = 11.sp, color = Color(0xFF8E8E93))
    }
}

// ===== صفحة تفاصيل الحملة =====
@Composable
fun CampaignDetailScreen(
    campaign: TreeCampaign,
    onBackClick: () -> Unit,
    onJoinClick: () -> Unit
) {
    val remainingTrees = campaign.totalTrees - campaign.plantedTrees
    val remainingVolunteers = campaign.totalVolunteers - campaign.registeredVolunteers

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F0)),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            // صورة الحملة
            item {
                Box(modifier = Modifier.fillMaxWidth().height(260.dp)) {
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
                                listOf(Color.Black.copy(0.4f), Color.Transparent,
                                    Color.Black.copy(0.5f))))
                    )
                    // زر الرجوع
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.padding(12.dp).statusBarsPadding()
                            .background(Color.Black.copy(0.3f), CircleShape).size(40.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null,
                            tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    // عنوان الحملة في الأسفل
                    Column(
                        modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
                    ) {
                        Text(campaign.title, color = Color.White,
                            fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Place, null,
                                tint = Color(0xFFC8E6C9), modifier = Modifier.size(14.dp))
                            Text(" ${campaign.wilaya}", color = Color(0xFFC8E6C9), fontSize = 13.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Icon(Icons.Default.CalendarToday, null,
                                tint = Color(0xFFC8E6C9), modifier = Modifier.size(13.dp))
                            Text(" ${campaign.startDate}", color = Color(0xFFC8E6C9), fontSize = 12.sp)
                        }
                    }
                }
            }

            // ===== بطاقات الإحصاءات الأربع =====
            item {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("إحصاءات الحملة", fontSize = 16.sp,
                        fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        DetailStatCard(
                            value = "${campaign.plantedTrees}",
                            label = "شجرة مزروعة",
                            sub = "من أصل ${campaign.totalTrees}",
                            icon = Icons.Default.Forest,
                            color = Color(0xFF1B5E38),
                            modifier = Modifier.weight(1f)
                        )
                        DetailStatCard(
                            value = "$remainingTrees",
                            label = "شجرة متبقية",
                            sub = "تحتاج للزراعة",
                            icon = Icons.Default.NaturePeople,
                            color = Color(0xFFE65100),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        DetailStatCard(
                            value = "${campaign.registeredVolunteers}",
                            label = "متطوع مسجل",
                            sub = "من أصل ${campaign.totalVolunteers}",
                            icon = Icons.Default.People,
                            color = Color(0xFF1565C0),
                            modifier = Modifier.weight(1f)
                        )
                        DetailStatCard(
                            value = "$remainingVolunteers",
                            label = "مكان شاغر",
                            sub = "للتطوع الآن",
                            icon = Icons.Default.PersonAdd,
                            color = Color(0xFF6A1B9A),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    // نسبة بقاء الأشجار
                    if (campaign.status != "مقررة") {
                        Spacer(modifier = Modifier.height(10.dp))
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Favorite, null,
                                    tint = Color(0xFF1B5E38), modifier = Modifier.size(22.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("نسبة بقاء الأشجار",
                                        fontSize = 13.sp, color = Color(0xFF48484A))
                                    LinearProgressIndicator(
                                        progress = { campaign.survivalRate / 100f },
                                        modifier = Modifier.fillMaxWidth().height(6.dp)
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = Color(0xFF1B5E38),
                                        trackColor = Color(0xFFE8F5E9)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("${campaign.survivalRate.toInt()}%",
                                    fontSize = 18.sp, fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B5E38))
                            }
                        }
                    }
                }
            }

            // ===== أدوار التطوع =====
            if (campaign.status != "منتهية") {
                item {
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        Text("أدوار التطوع المتاحة",
                            fontSize = 16.sp, fontWeight = FontWeight.Bold,
                            color = Color(0xFF1C1C1E))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("اختر دورك في هذه الحملة",
                            fontSize = 12.sp, color = Color(0xFF8E8E93))
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
                items(campaign.volunteerRoles) { role ->
                    VolunteerRoleCard(role = role)
                }
            }
        }

        // زر التطوع
        if (campaign.status != "منتهية") {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.White)
                    .navigationBarsPadding()
                    .padding(16.dp)
            ) {
                Button(
                    onClick = onJoinClick,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38))
                ) {
                    Icon(Icons.Default.VolunteerActivism, null,
                        tint = Color.White, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("تطوع في هذه الحملة",
                        color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// ===== بطاقة الإحصائية =====
@Composable
fun DetailStatCard(
    value: String,
    label: String,
    sub: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .background(color.copy(0.12f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = color)
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1C1C1E))
            Text(sub, fontSize = 11.sp, color = Color(0xFF8E8E93))
        }
    }
}

// ===== بطاقة دور التطوع =====
@Composable
fun VolunteerRoleCard(role: VolunteerRole) {
    val remaining = role.totalNeeded - role.registered
    val isFull = remaining == 0
    val progress = role.registered.toFloat() / role.totalNeeded
    // لون الشارة حسب الإلحاح
    val urgencyColor = when {
        isFull -> Color(0xFF9E9E9E)
        remaining <= 3 -> Color(0xFFE65100)
        remaining <= 8 -> Color(0xFFF9A825)
        else -> Color(0xFF1B5E38)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isFull) Color(0xFFF5F5F5) else Color.White
        ),
        elevation = CardDefaults.cardElevation(0.dp),
        border = if (isFull) null else androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // أيقونة الدور في دائرة متدرجة
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .then(
                        if (isFull) Modifier.background(Color(0xFFEEEEEE), CircleShape)
                        else Modifier.background(
                            brush = Brush.linearGradient(
                                listOf(Color(0xFFE8F5E9), Color(0xFFC8E6C9))
                            ),
                            shape = CircleShape
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(role.icon, null,
                    tint = if (isFull) Color(0xFF9E9E9E) else Color(0xFF1B5E38),
                    modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(role.title, fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isFull) Color(0xFF9E9E9E) else Color(0xFF1C1C1E))
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { progress.coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = if (isFull) Color(0xFF9E9E9E) else Color(0xFF1B5E38),
                    trackColor = Color(0xFFE0E0E0)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text("${role.registered} من ${role.totalNeeded} متطوع",
                    fontSize = 11.sp, color = Color(0xFF8E8E93))
            }

            Spacer(modifier = Modifier.width(12.dp))

            // شارة المتبقي — لون حسب الإلحاح
            Box(
                modifier = Modifier
                    .background(
                        urgencyColor.copy(0.1f),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    if (isFull) "ممتلئ" else "$remaining\nمكان",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = urgencyColor,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

// ===== نافذة التطوع =====
@Composable
fun JoinCampaignDialog(
    campaign: TreeCampaign,
    onDismiss: () -> Unit
) {
    var selectedRole by remember { mutableStateOf<VolunteerRole?>(null) }
    var confirmed by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                if (!confirmed) {
                    Text("اختر دورك في الحملة",
                        fontSize = 17.sp, fontWeight = FontWeight.Bold,
                        color = Color(0xFF1C1C1E))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(campaign.title, fontSize = 13.sp, color = Color(0xFF8E8E93))
                    Spacer(modifier = Modifier.height(16.dp))

                    campaign.volunteerRoles
                        .filter { it.registered < it.totalNeeded }
                        .forEach { role ->
                            val isSelected = selectedRole?.id == role.id
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .background(
                                        if (isSelected) Color(0xFFE8F5E9) else Color(0xFFF5F5F5),
                                        RoundedCornerShape(12.dp)
                                    )
                                    .clickable { selectedRole = role }
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(role.icon, null,
                                    tint = if (isSelected) Color(0xFF1B5E38) else Color(0xFF8E8E93),
                                    modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(role.title, fontSize = 14.sp,
                                    color = if (isSelected) Color(0xFF1B5E38) else Color(0xFF48484A),
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    modifier = Modifier.weight(1f))
                                Text("${role.totalNeeded - role.registered} مكان",
                                    fontSize = 11.sp, color = Color(0xFF8E8E93))
                            }
                        }

                    Spacer(modifier = Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)) { Text("إلغاء") }
                        Button(
                            onClick = { if (selectedRole != null) confirmed = true },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            enabled = selectedRole != null,
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38))
                        ) { Text("تأكيد", color = Color.White) }
                    }
                } else {
                    // رسالة النجاح
                    Column(horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier.size(70.dp)
                                .background(Color(0xFFE8F5E9), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.CheckCircle, null,
                                tint = Color(0xFF1B5E38), modifier = Modifier.size(40.dp))
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("تم التسجيل بنجاح! 🌳",
                            fontSize = 18.sp, fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E38))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("انضممت كـ ${selectedRole?.title}\nفي ${campaign.title}",
                            fontSize = 13.sp, color = Color(0xFF48484A),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(onClick = onDismiss,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38))
                        ) { Text("ممتاز!", color = Color.White, fontSize = 15.sp) }
                    }
                }
            }
        }
    }
}
