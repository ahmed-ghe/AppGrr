package com.example.appgreen.ui.screens.menu

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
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
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest

// ===== القائمة الجانبية الرئيسية =====
@Composable
fun ProfileMenuScreen(
    onCloseDrawer: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onMapClick: () -> Unit = {},
    onMarketClick: () -> Unit = {},
    onOrdersClick: () -> Unit = {},
    onCampaignsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onDonationsClick: () -> Unit = {}
) {
    var selectedItem by remember { mutableStateOf("الصفحة الرئيسية") }
    val scrollState = rememberScrollState()

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f))
                .clickable { onCloseDrawer() }
        ) {
            Row(modifier = Modifier.fillMaxSize()) {

                // محتوى القائمة — 85% من العرض
                Card(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(0.85f)
                        .clickable(enabled = false) {}, // منع إغلاق عند الضغط داخل القائمة
                    shape = RoundedCornerShape(
                        topStart = 0.dp, bottomStart = 0.dp,
                        topEnd = 28.dp, bottomEnd = 28.dp
                    ),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 20.dp)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {

                        // رأس القائمة
                        DrawerHeader(onProfileClick = {
                            selectedItem = "معلوماتي"
                            onProfileClick()
                        })

                        // عناصر القائمة القابلة للتمرير
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(scrollState)
                                .padding(vertical = 8.dp)
                        ) {
                            // المجموعة الرئيسية
                            DrawerSectionLabel("الرئيسية")

                            DrawerMenuItem(
                                label = "الصفحة الرئيسية",
                                icon = Icons.Default.Home,
                                isSelected = selectedItem == "الصفحة الرئيسية",
                                onClick = {
                                    selectedItem = "الصفحة الرئيسية"
                                    onHomeClick()
                                }
                            )
                            DrawerMenuItem(
                                label = "خريطة الحملات",
                                icon = Icons.Default.Map,
                                isSelected = selectedItem == "خريطة الحملات",
                                onClick = {
                                    selectedItem = "خريطة الحملات"
                                    onCloseDrawer()
                                    onMapClick()
                                }
                            )
                            DrawerMenuItem(
                                label = "حملات التشجير",
                                icon = Icons.Default.Forest,
                                isSelected = selectedItem == "حملات التشجير",
                                onClick = {
                                    selectedItem = "حملات التشجير"
                                    onCloseDrawer()
                                    onCampaignsClick()
                                }
                            )
                            DrawerMenuItem(
                                label = "التبرعات للمشاريع",
                                icon = Icons.Default.VolunteerActivism,
                                isSelected = selectedItem == "التبرعات للمشاريع",
                                onClick = {
                                    selectedItem = "التبرعات للمشاريع"
                                    onCloseDrawer()
                                    onDonationsClick()
                                }
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // مجموعة التسوق
                            DrawerSectionLabel("التسوق والخدمات")

                            DrawerMenuItem(
                                label = "السوق الفلاحي",
                                icon = Icons.Default.Storefront,
                                isSelected = selectedItem == "السوق الفلاحي",
                                onClick = {
                                    selectedItem = "السوق الفلاحي"
                                    onCloseDrawer()
                                    onMarketClick()
                                }
                            )
                            DrawerMenuItem(
                                label = "طلباتي",
                                icon = Icons.Default.ShoppingBag,
                                isSelected = selectedItem == "طلباتي",
                                badgeText = "3 جديد",
                                onClick = {
                                    selectedItem = "طلباتي"
                                    onCloseDrawer()
                                    onOrdersClick()
                                }
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // مجموعة الحساب
                            DrawerSectionLabel("حسابي")

                            DrawerMenuItem(
                                label = "معلوماتي الشخصية",
                                icon = Icons.Default.Person,
                                isSelected = selectedItem == "معلوماتي",
                                onClick = {
                                    selectedItem = "معلوماتي"
                                    onProfileClick()
                                }
                            )
                            DrawerMenuItem(
                                label = "الإشعارات",
                                icon = Icons.Default.Notifications,
                                isSelected = selectedItem == "الإشعارات",
                                badgeText = "2",
                                onClick = { selectedItem = "الإشعارات" }
                            )
                            DrawerMenuItem(
                                label = "الإعدادات",
                                icon = Icons.Default.Settings,
                                isSelected = selectedItem == "الإعدادات",
                                onClick = { selectedItem = "الإعدادات" }
                            )
                        }

                        // ذيل القائمة
                        DrawerFooter()
                    }
                }

                // منطقة التعتيم — 15% من العرض
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(0.15f)
                        .clickable { onCloseDrawer() }
                )
            }
        }
    }
}

// ===== رأس القائمة =====
@Composable
fun DrawerHeader(onProfileClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF0D3B1E), Color(0xFF1E5631)),
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end = androidx.compose.ui.geometry.Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
    ) {
        // نقاط زخرفية شفافة
        Box(modifier = Modifier.fillMaxSize()) {
            repeat(6) { i ->
                Box(
                    modifier = Modifier
                        .offset(
                            x = ((-30 + i * 40) % 200).dp,
                            y = ((10 + i * 30) % 180).dp
                        )
                        .size((10 + i % 3 * 6).dp)
                        .background(Color.White.copy(alpha = 0.06f), CircleShape)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            // صورة الملف الشخصي مع حلقة متدرجة (أخضر → ذهبي)
            Box(modifier = Modifier.size(80.dp)) {
                // حلقة متدرجة
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(2.dp)
                        .background(
                            Brush.sweepGradient(
                                listOf(Color(0xFF4CAF7A), Color(0xFFD4A017), Color(0xFF4CAF7A))
                            ),
                            CircleShape
                        )
                        .padding(3.dp)
                ) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data("https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&w=150&q=80")
                            .crossfade(true)
                            .build(),
                        contentDescription = "صورة الحساب",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .border(2.dp, Color.White, CircleShape)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .align(Alignment.BottomEnd)
                        .background(Color(0xFF43A047), CircleShape)
                        .border(1.5.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Check, null,
                        tint = Color.White, modifier = Modifier.size(11.dp))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // الاسم والشارة
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("رياض بن عمر", color = Color.White,
                    fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(Color(0xFFE5A93C), RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Icon(Icons.Default.Eco, null,
                        tint = Color.White, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("متطوع", color = Color.White,
                        fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // الولاية
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Place, null,
                    tint = Color(0xFFC8E6C9), modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("سطيف، الجزائر", color = Color(0xFFC8E6C9), fontSize = 13.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // إحصاءات سريعة
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black.copy(0.15f), RoundedCornerShape(12.dp))
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatColumn("127", "شجرة")
                VerticalDividerBox()
                StatColumn("5", "حملات")
                VerticalDividerBox()
                StatColumn("4.8 ★", "تقييم")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // زر تعديل الملف الشخصي
            OutlinedButton(
                onClick = onProfileClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, Color.White.copy(0.6f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Icon(Icons.Default.Edit, null,
                    modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("تعديل الملف الشخصي", fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun RowScope.StatColumn(value: String, label: String) {
    Column(
        modifier = Modifier.weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Text(label, color = Color.White.copy(0.7f), fontSize = 11.sp)
    }
}

@Composable
private fun VerticalDividerBox() {
    Box(modifier = Modifier.width(1.dp).height(28.dp)
        .background(Color.White.copy(0.2f)))
}

// ===== عنوان قسم =====
@Composable
fun DrawerSectionLabel(text: String) {
    Text(
        text = text,
        color = Color(0xFF8E8E93),
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
    )
}

// ===== عنصر قائمة =====
@Composable
fun DrawerMenuItem(
    label: String,
    icon: ImageVector,
    isSelected: Boolean,
    badgeText: String? = null,
    onClick: () -> Unit
) {
    val accentColors = mapOf(
        "الصفحة الرئيسية" to Color(0xFF1B5E38),
        "خريطة الحملات" to Color(0xFF1565C0),
        "حملات التشجير" to Color(0xFF2E7D52),
        "التبرعات للمشاريع" to Color(0xFFD4A017),
        "السوق الفلاحي" to Color(0xFFE65100),
        "طلباتي" to Color(0xFF6A1B9A),
        "معلوماتي الشخصية" to Color(0xFF1B5E38),
        "معلوماتي" to Color(0xFF1B5E38),
        "الإشعارات" to Color(0xFFC62828),
        "الإعدادات" to Color(0xFF48484A)
    )
    val accent = accentColors[label] ?: Color(0xFF1B5E38)
    val bgColor = if (isSelected) Color(0xFFE2F6EC) else Color.Transparent
    val textColor = if (isSelected) Color(0xFF1B5E38) else Color(0xFF2C2C2E)
    val iconColor = if (isSelected) accent else Color(0xFF8E8E93)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 2.dp)
            .background(bgColor, RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(end = 12.dp)
    ) {
        // شريط جانبي أخضر عند التحديد
        if (isSelected) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(44.dp)
                    .align(Alignment.CenterEnd)
                    .background(Color(0xFF1B5E38), RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp))
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, top = 13.dp, bottom = 13.dp, end = 16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(
                        if (isSelected) accent.copy(0.1f)
                        else Color(0xFFF5F5F5),
                        RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = iconColor, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                label, color = textColor, fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )
            if (badgeText != null) {
                Box(
                    modifier = Modifier
                        .background(Color(0xFF1B5E38), RoundedCornerShape(12.dp))
                        .padding(horizontal = 9.dp, vertical = 3.dp)
                ) {
                    Text(badgeText, color = Color.White,
                        fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            } else if (isSelected) {
                Icon(Icons.Default.ChevronLeft, null,
                    tint = Color(0xFF1B5E38), modifier = Modifier.size(18.dp))
            }
        }
    }
}

// ===== ذيل القائمة =====
@Composable
fun DrawerFooter() {
    Column(modifier = Modifier.fillMaxWidth()) {
        HorizontalDivider(color = Color(0xFFF0F0F0))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { }
                .padding(horizontal = 22.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(Color(0xFFFEF2F2), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, null,
                    tint = Color(0xFFC62828), modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text("تسجيل الخروج", color = Color(0xFFC62828),
                fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        Text("الإصدار 1.0.0", color = Color(0xFFBDBDBD),
            fontSize = 11.sp,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 16.dp))
    }
}
