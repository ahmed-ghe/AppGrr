package com.example.appgreen.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun PersonalInfoScreen(onBackClick: () -> Unit = {}) {
    var isEditing by remember { mutableStateOf(false) }

    // بيانات المستخدم
    var fullName by remember { mutableStateOf("رياض بن عمر") }
    var email by remember { mutableStateOf("riyad.benomar@gmail.com") }
    var phone by remember { mutableStateOf("0550 12 34 56") }
    var wilaya by remember { mutableStateOf("سطيف") }
    var commune by remember { mutableStateOf("عين الكبيرة") }
    var address by remember { mutableStateOf("حي 300 مسكن، بناية 12") }
    var birthDate by remember { mutableStateOf("15/03/1995") }
    var gender by remember { mutableStateOf("ذكر") }
    var profession by remember { mutableStateOf("فلاح") }
    var bio by remember { mutableStateOf("فلاح وعاشق الطبيعة، مهتم بحملات التشجير وحماية البيئة في الجزائر 🌱") }

    var showSaveDialog by remember { mutableStateOf(false) }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color(0xFFF5F5F0),
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null,
                            tint = Color(0xFF1B5E38))
                    }
                    Text(
                        "معلوماتي الشخصية",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E38),
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = {
                        if (isEditing) {
                            showSaveDialog = true
                        } else {
                            isEditing = true
                        }
                    }) {
                        Text(
                            if (isEditing) "حفظ" else "تعديل",
                            color = Color(0xFF1B5E38),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                // ===== رأس الملف الشخصي =====
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFF1B5E38), Color(0xFF2E7D52))
                            )
                        )
                        .padding(vertical = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        // صورة الحساب
                        Box(modifier = Modifier.size(90.dp)) {
                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data("https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&w=150&q=80")
                                    .crossfade(true).build(),
                                contentDescription = "صورة شخصية",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                                    .border(3.dp, Color.White, CircleShape)
                            )
                            if (isEditing) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .align(Alignment.BottomEnd)
                                        .background(Color(0xFF1B5E38), CircleShape)
                                        .border(2.dp, Color.White, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.CameraAlt, null,
                                        tint = Color.White, modifier = Modifier.size(15.dp))
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(fullName, color = Color.White,
                            fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Place, null,
                                tint = Color(0xFFC8E6C9), modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("$wilaya، الجزائر",
                                color = Color(0xFFC8E6C9), fontSize = 13.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        // شارات
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ProfileBadge("متطوع", Icons.Default.Eco, Color(0xFFE5A93C))
                            ProfileBadge("حساب موثق", Icons.Default.Verified, Color(0xFF43A047))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ===== نبذة شخصية =====
                ProfileSection(title = "نبذة شخصية", icon = Icons.Default.Info) {
                    if (isEditing) {
                        OutlinedTextField(
                            value = bio,
                            onValueChange = { bio = it },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            minLines = 2,
                            colors = greenFieldColors()
                        )
                    } else {
                        Text(bio, fontSize = 14.sp, color = Color(0xFF48484A),
                            lineHeight = 22.sp)
                    }
                }

                // ===== المعلومات الأساسية =====
                ProfileSection(title = "المعلومات الأساسية", icon = Icons.Default.Person) {
                    ProfileField(
                        label = "الاسم الكامل",
                        value = fullName,
                        icon = Icons.Default.Badge,
                        isEditing = isEditing,
                        onValueChange = { fullName = it }
                    )
                    ProfileField(
                        label = "تاريخ الميلاد",
                        value = birthDate,
                        icon = Icons.Default.CalendarToday,
                        isEditing = isEditing,
                        onValueChange = { birthDate = it }
                    )
                    ProfileField(
                        label = "الجنس",
                        value = gender,
                        icon = Icons.Default.Wc,
                        isEditing = isEditing,
                        onValueChange = { gender = it }
                    )
                    ProfileField(
                        label = "المهنة",
                        value = profession,
                        icon = Icons.Default.Work,
                        isEditing = isEditing,
                        onValueChange = { profession = it }
                    )
                }

                // ===== معلومات الاتصال =====
                ProfileSection(title = "معلومات الاتصال", icon = Icons.Default.ContactPhone) {
                    ProfileField(
                        label = "البريد الإلكتروني",
                        value = email,
                        icon = Icons.Default.Email,
                        isEditing = isEditing,
                        onValueChange = { email = it }
                    )
                    ProfileField(
                        label = "رقم الهاتف",
                        value = phone,
                        icon = Icons.Default.Phone,
                        isEditing = isEditing,
                        onValueChange = { phone = it }
                    )
                }

                // ===== العنوان =====
                ProfileSection(title = "العنوان", icon = Icons.Default.LocationOn) {
                    ProfileField(
                        label = "الولاية",
                        value = wilaya,
                        icon = Icons.Default.Map,
                        isEditing = isEditing,
                        onValueChange = { wilaya = it }
                    )
                    ProfileField(
                        label = "البلدية",
                        value = commune,
                        icon = Icons.Default.Place,
                        isEditing = isEditing,
                        onValueChange = { commune = it }
                    )
                    ProfileField(
                        label = "العنوان التفصيلي",
                        value = address,
                        icon = Icons.Default.Home,
                        isEditing = isEditing,
                        onValueChange = { address = it }
                    )
                }

                // ===== الإحصاءات =====
                ProfileSection(title = "إحصاءاتي", icon = Icons.Default.BarChart) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatCard("127", "شجرة مزروعة", Icons.Default.Forest,
                            Color(0xFF1B5E38), Modifier.weight(1f))
                        StatCard("5", "حملة مشارَك فيها", Icons.Default.Groups,
                            Color(0xFF1565C0), Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatCard("12", "طلب مكتمل", Icons.Default.ShoppingBag,
                            Color(0xFF6A1B9A), Modifier.weight(1f))
                        StatCard("4.8", "تقييم عام", Icons.Default.Star,
                            Color(0xFFE5A93C), Modifier.weight(1f))
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        // ===== حوار الحفظ =====
        if (showSaveDialog) {
            AlertDialog(
                onDismissRequest = { showSaveDialog = false },
                confirmButton = {
                    Button(
                        onClick = {
                            isEditing = false
                            showSaveDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1B5E38)
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("حفظ", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        isEditing = false
                        showSaveDialog = false
                    }) {
                        Text("إلغاء", color = Color(0xFF8E8E93))
                    }
                },
                title = {
                    Text("حفظ التعديلات", fontWeight = FontWeight.Bold,
                        color = Color(0xFF1C1C1E))
                },
                text = {
                    Text("هل تريد حفظ التعديلات على معلوماتك الشخصية؟",
                        color = Color(0xFF48484A))
                },
                shape = RoundedCornerShape(20.dp),
                containerColor = Color.White
            )
        }
    }
}

// ===== مكونات مساعدة =====

@Composable
fun ProfileBadge(text: String, icon: ImageVector, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(color, RoundedCornerShape(12.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Icon(icon, null, tint = Color.White, modifier = Modifier.size(12.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ProfileSection(
    title: String,
    icon: ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color(0xFFE8F5E9), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = Color(0xFF1B5E38),
                        modifier = Modifier.size(17.dp))
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(title, fontSize = 15.sp,
                    fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
            }
            Spacer(modifier = Modifier.height(14.dp))
            content()
        }
    }
}

@Composable
fun ProfileField(
    label: String,
    value: String,
    icon: ImageVector,
    isEditing: Boolean,
    onValueChange: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(label, fontSize = 12.sp, color = Color(0xFF8E8E93),
            fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(6.dp))
        if (isEditing) {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                leadingIcon = {
                    Icon(icon, null, tint = Color(0xFF1B5E38),
                        modifier = Modifier.size(18.dp))
                },
                colors = greenFieldColors()
            )
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF8F8F6), RoundedCornerShape(10.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(icon, null, tint = Color(0xFF1B5E38),
                    modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(value, fontSize = 14.sp, color = Color(0xFF1C1C1E))
            }
        }
    }
}

@Composable
fun StatCard(
    value: String,
    label: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(0.08f)),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(value, fontSize = 20.sp,
                fontWeight = FontWeight.Bold, color = color)
            Text(label, fontSize = 11.sp, color = color.copy(0.7f))
        }
    }
}

@Composable
private fun greenFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Color(0xFF1B5E38),
    unfocusedBorderColor = Color(0xFFE0E0E0),
    cursorColor = Color(0xFF1B5E38),
    focusedLabelColor = Color(0xFF1B5E38)
)
