package com.example.appgreen.ui.screens.map

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.maps.android.compose.*

// ===== نماذج البيانات =====
data class CampaignMarker(
    val id: Int,
    val title: String,
    val wilaya: String,
    val status: String,
    val latLng: LatLng,
    val totalTrees: Int,
    val plantedTrees: Int,
    val totalVolunteers: Int,
    val registeredVolunteers: Int,
    val startDate: String,
    val endDate: String
)

@Composable
fun CampaignMapScreen(
    onBackClick: () -> Unit = {},
    onJoinClick: () -> Unit = {}
) {
    var selectedMarker by remember { mutableStateOf<CampaignMarker?>(null) }
    var selectedFilter by remember { mutableStateOf("الكل") }
    var showBottomSheet by remember { mutableStateOf(false) }
    var mapType by remember { mutableStateOf(MapType.NORMAL) }

    val filters = listOf("الكل", "جارية", "مقررة", "منتهية")

    val campaigns = remember {
        listOf(
            CampaignMarker(1, "حملة سطيف الخضراء", "سطيف", "جارية",
                LatLng(36.1898, 5.4108), 500, 320, 80, 53, "01/06/2025", "30/06/2025"),
            CampaignMarker(2, "السد الأخضر - برج بوعريريج", "برج بوعريريج", "مقررة",
                LatLng(36.0731, 4.7631), 1200, 0, 150, 42, "15/07/2025", "15/08/2025"),
            CampaignMarker(3, "تشجير تيزي وزو", "تيزي وزو", "منتهية",
                LatLng(36.7167, 4.0500), 800, 800, 100, 100, "01/03/2025", "31/03/2025"),
            CampaignMarker(4, "مبادرة باتنة الخضراء", "باتنة", "جارية",
                LatLng(35.5550, 6.1740), 600, 180, 90, 34, "10/06/2025", "10/07/2025"),
            CampaignMarker(5, "تشجير عنابة الساحلية", "عنابة", "مقررة",
                LatLng(36.9000, 7.7667), 400, 0, 60, 18, "01/08/2025", "31/08/2025"),
            CampaignMarker(6, "واحة ورقلة الخضراء", "ورقلة", "جارية",
                LatLng(31.9539, 5.3350), 300, 90, 50, 22, "05/06/2025", "05/07/2025"),
        )
    }

    val filteredCampaigns = remember(selectedFilter) {
        if (selectedFilter == "الكل") campaigns
        else campaigns.filter { it.status == selectedFilter }
    }

    // الجزائر العاصمة كمركز افتراضي
    val algeriaCenter = LatLng(28.0339, 1.6596)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(algeriaCenter, 5f)
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Box(modifier = Modifier.fillMaxSize()) {

            // ===== خريطة Google Maps =====
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(
                    isMyLocationEnabled = false,
                    mapType = mapType
                ), // تم تغييرها لـ false لتجنب طلبات الأذونات الفورية
                uiSettings = MapUiSettings(
                    zoomControlsEnabled = false,
                    myLocationButtonEnabled = false,
                    compassEnabled = true
                )
            ) {
                filteredCampaigns.forEach { campaign ->
                    key(campaign.id) {
                        val markerState = rememberMarkerState(position = campaign.latLng)
                        val markerColor = when (campaign.status) {
                            "جارية" -> BitmapDescriptorFactory.HUE_GREEN
                            "مقررة" -> BitmapDescriptorFactory.HUE_BLUE
                            else -> BitmapDescriptorFactory.HUE_ORANGE
                        }
                        Marker(
                            state = markerState,
                            title = campaign.title,
                            snippet = "${campaign.wilaya} • ${campaign.status}",
                            icon = BitmapDescriptorFactory.defaultMarker(markerColor),
                            onClick = {
                                selectedMarker = campaign
                                showBottomSheet = true
                                false
                            }
                        )
                    }
                }
            }

            // ===== شريط العنوان العلوي =====
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
            ) {
                // شريط التنقل
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color(0xFF1B5E38))
                    }
                    Text(
                        "خريطة الحملات",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E38),
                        modifier = Modifier.weight(1f)
                    )
                    // زر تغيير نوع الخريطة
                    IconButton(onClick = {
                        mapType = if (mapType == MapType.NORMAL)
                            MapType.SATELLITE else MapType.NORMAL
                    }) {
                        Icon(
                            if (mapType == MapType.NORMAL) Icons.Default.Satellite
                            else Icons.Default.Map,
                            null, tint = Color(0xFF1B5E38)
                        )
                    }
                }

                // فلتر الحالة
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White.copy(alpha = 0.95f))
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filters) { filter ->
                        val color = when (filter) {
                            "جارية" -> Color(0xFF1B5E38)
                            "مقررة" -> Color(0xFF1565C0)
                            "منتهية" -> Color(0xFF757575)
                            else -> Color(0xFF1B5E38)
                        }
                        val isSelected = selectedFilter == filter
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
                                    fontWeight = if (isSelected) FontWeight.Bold
                                    else FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }

            // ===== مفتاح الألوان =====
            Card(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 16.dp, bottom = 180.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    LegendItem(Color(0xFF1B5E38), "جارية")
                    Spacer(modifier = Modifier.height(4.dp))
                    LegendItem(Color(0xFF1565C0), "مقررة")
                    Spacer(modifier = Modifier.height(4.dp))
                    LegendItem(Color(0xFFE65100), "منتهية")
                }
            }

            // ===== زر موقعي الحالي =====
            FloatingActionButton(
                onClick = {
                    // التوجه لموقع المستخدم
                },
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 16.dp, bottom = 100.dp),
                containerColor = Color.White,
                contentColor = Color(0xFF1B5E38)
            ) {
                Icon(Icons.Default.MyLocation, contentDescription = "موقعي")
            }

            // ===== عداد الحملات =====
            Card(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 16.dp, bottom = 100.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1B5E38)),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "${filteredCampaigns.size}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text("حملة", fontSize = 11.sp, color = Color.White.copy(0.8f))
                }
            }

            // ===== البطاقة السفلية عند الضغط على ماركر =====
            if (showBottomSheet && selectedMarker != null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                ) {
                    CampaignBottomCard(
                        campaign = selectedMarker!!,
                        onClose = {
                            showBottomSheet = false
                            selectedMarker = null
                        },
                        onJoin = onJoinClick
                    )
                }
            }
        }
    }
}

// ===== عنصر مفتاح الألوان =====
@Composable
fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, CircleShape)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(label, fontSize = 11.sp, color = Color(0xFF48484A))
    }
}

// ===== بطاقة تفاصيل الحملة السفلية =====
@Composable
fun CampaignBottomCard(
    campaign: CampaignMarker,
    onClose: () -> Unit,
    onJoin: () -> Unit
) {
    val statusColor = when (campaign.status) {
        "جارية" -> Color(0xFF1B5E38)
        "مقررة" -> Color(0xFF1565C0)
        else -> Color(0xFF757575)
    }

    val remainingTrees = campaign.totalTrees - campaign.plantedTrees
    val remainingVolunteers = campaign.totalVolunteers - campaign.registeredVolunteers
    val treesProgress = campaign.plantedTrees.toFloat() / campaign.totalTrees
    val volunteersProgress = campaign.registeredVolunteers.toFloat() / campaign.totalVolunteers

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(12.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            // شريط السحب + زر الإغلاق
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(4.dp)
                        .background(Color(0xFFE0E0E0), RoundedCornerShape(2.2.dp))
                )
                IconButton(onClick = onClose, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Default.Close, null,
                        tint = Color(0xFF8E8E93), modifier = Modifier.size(18.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // العنوان والحالة
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        campaign.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1C1C1E)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Place, null,
                            tint = Color(0xFF8E8E93), modifier = Modifier.size(13.dp))
                        Text(" ${campaign.wilaya}",
                            fontSize = 12.sp, color = Color(0xFF8E8E93))
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Default.CalendarToday, null,
                            tint = Color(0xFF8E8E93), modifier = Modifier.size(12.dp))
                        Text(" ${campaign.startDate}",
                            fontSize = 12.sp, color = Color(0xFF8E8E93))
                    }
                }
                Box(
                    modifier = Modifier
                        .background(statusColor, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(campaign.status, color = Color.White,
                        fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ===== إحصاءات الأشجار =====
            MapStatRow(
                icon = Icons.Default.Forest,
                iconColor = Color(0xFF1B5E38),
                label = "الأشجار",
                current = campaign.plantedTrees,
                total = campaign.totalTrees,
                remaining = remainingTrees,
                remainingLabel = "شجرة متبقية",
                progress = treesProgress,
                progressColor = Color(0xFF1B5E38)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // ===== إحصاءات المتطوعين =====
            MapStatRow(
                icon = Icons.Default.People,
                iconColor = Color(0xFF1565C0),
                label = "المتطوعون",
                current = campaign.registeredVolunteers,
                total = campaign.totalVolunteers,
                remaining = remainingVolunteers,
                remainingLabel = "مكان شاغر",
                progress = volunteersProgress,
                progressColor = Color(0xFF1565C0)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ===== أزرار الإجراء =====
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = { /* فتح GPS */ },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFF1B5E38)
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp, Color(0xFF1B5E38)
                    )
                ) {
                    Icon(Icons.Default.Navigation, null,
                        modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("الاتجاهات", fontSize = 13.sp)
                }
                Button(
                    onClick = onJoin,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1B5E38)
                    ),
                    enabled = campaign.status != "منتهية"
                ) {
                    Icon(Icons.Default.VolunteerActivism, null,
                        tint = Color.White, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        if (campaign.status == "منتهية") "منتهية" else "تطوع",
                        color = Color.White, fontSize = 13.sp
                    )
                }
            }
        }
    }
}

// ===== صف إحصائية مع شريط تقدم =====
@Composable
fun MapStatRow(
    icon: ImageVector,
    iconColor: Color,
    label: String,
    current: Int,
    total: Int,
    remaining: Int,
    remainingLabel: String,
    progress: Float,
    progressColor: Color
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = iconColor, modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(5.dp))
                Text(label, fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold, color = Color(0xFF1C1C1E))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("$current / $total",
                    fontSize = 12.sp, fontWeight = FontWeight.Bold, color = iconColor)
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .background(
                            if (remaining > 0) iconColor.copy(0.1f)
                            else Color(0xFFE8F5E9),
                            RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 7.dp, vertical = 3.dp)
                ) {
                    Text(
                        if (remaining > 0) "$remaining $remainingLabel" else "مكتمل ✓",
                        fontSize = 10.sp,
                        color = if (remaining > 0) iconColor else Color(0xFF1B5E38),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = progressColor,
            trackColor = progressColor.copy(alpha = 0.15f)
        )
    }
}
