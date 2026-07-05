package com.example.appgreen.ui.screens.market

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddProductScreen(
    onBackClick: () -> Unit = {},
    onSubmit: () -> Unit = {}
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var selectedWilaya by remember { mutableStateOf("") }
    var isRent by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("المحاصيل") }
    var showWilayaDropdown by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    val categories = listOf("المحاصيل", "المعدات", "الأسمدة", "البذور", "الحيوانات")

    val wilayas = listOf(
        "أدرار", "الشلف", "الأغواط", "أم البواقي", "باتنة", "بجاية",
        "بسكرة", "بشار", "البليدة", "البويرة", "تمنراست", "تبسة",
        "تلمسان", "تيارت", "تيزي وزو", "الجزائر", "الجلفة",
        "جيجل", "سطيف", "سعيدة", "سكيكدة", "سيدي بلعباس",
        "عنابة", "قالمة", "قسنطينة", "المدية", "مستغانم",
        "المسيلة", "معسكر", "ورقلة", "وهران", "البيض",
        "إليزي", "برج بوعريريج", "بومرداس", "الطارف", "تندوف",
        "تيسمسيلت", "الوادي", "خنشلة", "سوق أهراس", "تيبازة",
        "ميلة", "عين الدفلة", "النعامة", "عين تموشنت", "غرداية", "غليزان",
        "تيميمون", "برج باجي مختار", "أولاد جلال", "بني عباس",
        "عين صالح", "عين قزام", "تقرت", "جانت", "المغير", "المنيعة"
    )

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color(0xFFF5F5F0),
            topBar = {
                AddProductTopBar(onBackClick = onBackClick)
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 32.dp)
            ) {
                // Image Upload Section
                ImageUploadSection()

                Spacer(modifier = Modifier.height(16.dp))

                // Form Fields
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Sale or Rent Toggle
                    SaleRentToggle(isRent = isRent, onToggle = { isRent = it })

                    // Category Selector
                    CategorySelector(
                        categories = categories,
                        selected = selectedCategory,
                        onSelect = { selectedCategory = it }
                    )

                    // Title Field
                    FormField(
                        label = "عنوان الإعلان",
                        value = title,
                        onValueChange = { title = it },
                        placeholder = "مثال: جرار زراعي 70 HP",
                        leadingIcon = Icons.Default.Title
                    )

                    // Description Field
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("الوصف") },
                        placeholder = { Text("اكتب وصفاً تفصيلياً للمنتج أو الخدمة...") },
                        leadingIcon = {
                            Icon(Icons.Default.Description, contentDescription = null,
                                tint = Color(0xFF1B5E38))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        minLines = 3,
                        maxLines = 5,
                        colors = OutlinedTextFieldDefaults.colors(
                             focusedBorderColor = Color(0xFF1B5E38),
                             unfocusedBorderColor = Color(0xFFE5E5EA),
                             focusedContainerColor = Color.White,
                             unfocusedContainerColor = Color.White,
                             focusedLabelColor = Color(0xFF1B5E38)
                         )
                    )

                    // Price Field
                    FormField(
                        label = if (isRent) "السعر (دج/يوم)" else "السعر (دج)",
                        value = price,
                        onValueChange = { price = it },
                        placeholder = if (isRent) "مثال: 15000" else "مثال: 500",
                        leadingIcon = Icons.Default.AttachMoney,
                        keyboardType = KeyboardType.Number
                    )

                    // Wilaya Dropdown
                    WilayaDropdown(
                        selected = selectedWilaya,
                        wilayas = wilayas,
                        expanded = showWilayaDropdown,
                        onExpandChange = { showWilayaDropdown = it },
                        onSelect = { selectedWilaya = it; showWilayaDropdown = false }
                    )

                    // Contact Info Card
                    ContactInfoCard()

                    // Submit Button
                    Button(
                        onClick = {
                            if (title.isNotBlank() && price.isNotBlank() && selectedWilaya.isNotBlank()) {
                                showSuccessDialog = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1B5E38)
                        )
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null,
                            tint = Color.White, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "نشر الإعلان",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Success Dialog
        if (showSuccessDialog) {
            AlertDialog(
                onDismissRequest = { showSuccessDialog = false },
                confirmButton = {
                    Button(
                        onClick = {
                            showSuccessDialog = false
                            onSubmit()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E38)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("العودة للسوق", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showSuccessDialog = false }) {
                        Text("إضافة آخر", color = Color(0xFF1B5E38))
                    }
                },
                title = {
                    Text("تم النشر بنجاح! 🎉", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                },
                text = {
                    Text("تم نشر إعلانك في السوق الفلاحي. سيتم مراجعته خلال 24 ساعة.")
                },
                containerColor = Color.White,
                shape = RoundedCornerShape(20.dp)
            )
        }
    }
}

@Composable
fun AddProductTopBar(onBackClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(
                    colors = listOf(Color(0xFF1B5E38), Color(0xFF2E7D52))
                )
            )
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        // Back button
        IconButton(
            onClick = onBackClick,
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(Color.White.copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع",
                    tint = Color.White, modifier = Modifier.size(20.dp))
            }
        }

        // Title centered
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "إضافة إعلان",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "السوق الفلاحي",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 13.sp
            )
        }
    }
}

@Composable
fun ImageUploadSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Text(
            text = "صور الإعلان",
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = Color(0xFF1C1C1E)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "أضف حتى 5 صور لمنتجك",
            fontSize = 12.sp,
            color = Color(0xFF8E8E93)
        )
        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            // Main upload box
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color(0xFFF0FBF5), RoundedCornerShape(16.dp))
                    .border(2.dp, Color(0xFF1B5E38), RoundedCornerShape(16.dp))
                    .clickable { },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.AddAPhoto,
                        contentDescription = null,
                        tint = Color(0xFF1B5E38),
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("أضف صورة", fontSize = 10.sp, color = Color(0xFF1B5E38),
                        fontWeight = FontWeight.Bold)
                }
            }

            // Placeholder image slots
            repeat(4) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(16.dp))
                        .border(1.dp, Color(0xFFE5E5EA), RoundedCornerShape(16.dp))
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Image,
                        contentDescription = null,
                        tint = Color(0xFFBDBDBD),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SaleRentToggle(isRent: Boolean, onToggle: (Boolean) -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("نوع الإعلان", fontWeight = FontWeight.Bold,
                fontSize = 14.sp, color = Color(0xFF1C1C1E))
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf(false to "للبيع", true to "للإيجار").forEach { (rentValue, label) ->
                    val isSelected = isRent == rentValue
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .background(
                                color = if (isSelected) Color(0xFF1B5E38) else Color(0xFFF0F0F0),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { onToggle(rentValue) },
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                if (rentValue) Icons.Default.Loop else Icons.Default.Sell,
                                contentDescription = null,
                                tint = if (isSelected) Color.White else Color(0xFF8E8E93),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = label,
                                color = if (isSelected) Color.White else Color(0xFF48484A),
                                fontSize = 14.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CategorySelector(
    categories: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("الفئة", fontWeight = FontWeight.Bold,
                fontSize = 14.sp, color = Color(0xFF1C1C1E))
            Spacer(modifier = Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                itemsIndexed(categories) { _, category ->
                    val isSelected = selected == category
                    val (icon, color) = when (category) {
                        "المحاصيل" -> Icons.Default.Grass to Color(0xFF2E7D52)
                        "المعدات" -> Icons.Default.Build to Color(0xFF1565C0)
                        "الأسمدة" -> Icons.Default.Science to Color(0xFF6A1B9A)
                        "البذور" -> Icons.Default.Spa to Color(0xFF558B2F)
                        "الحيوانات" -> Icons.Default.Pets to Color(0xFF795548)
                        else -> Icons.Default.Category to Color(0xFF1B5E38)
                    }
                    Column(
                        modifier = Modifier
                            .background(
                                color = if (isSelected) color.copy(alpha = 0.1f) else Color(0xFFF5F5F5),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .border(
                                width = if (isSelected) 2.dp else 0.dp,
                                color = if (isSelected) color else Color.Transparent,
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clickable { onSelect(category) }
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            icon, contentDescription = category,
                            tint = if (isSelected) color else Color(0xFF8E8E93),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = category,
                            fontSize = 11.sp,
                            color = if (isSelected) color else Color(0xFF8E8E93),
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    leadingIcon: androidx.compose.ui.graphics.vector.ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = { Text(placeholder, color = Color(0xFFBDBDBD)) },
        leadingIcon = {
            Icon(leadingIcon, contentDescription = null, tint = Color(0xFF1B5E38))
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        singleLine = keyboardType != KeyboardType.Text,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF1B5E38),
            unfocusedBorderColor = Color(0xFFE5E5EA),
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedLabelColor = Color(0xFF1B5E38)
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WilayaDropdown(
    selected: String,
    wilayas: List<String>,
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onSelect: (String) -> Unit
) {
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = onExpandChange
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text("الولاية") },
            placeholder = { Text("اختر ولايتك") },
            leadingIcon = {
                Icon(Icons.Default.Place, contentDescription = null, tint = Color(0xFF1B5E38))
            },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF1B5E38),
                unfocusedBorderColor = Color(0xFFE5E5EA),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedLabelColor = Color(0xFF1B5E38)
            )
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandChange(false) },
            modifier = Modifier.background(Color.White)
        ) {
            wilayas.forEach { wilaya ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = wilaya,
                            color = if (wilaya == selected) Color(0xFF1B5E38) else Color(0xFF1C1C1E),
                            fontWeight = if (wilaya == selected) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    onClick = { onSelect(wilaya) },
                    leadingIcon = if (wilaya == selected) ({
                        Icon(Icons.Default.Check, contentDescription = null,
                            tint = Color(0xFF1B5E38), modifier = Modifier.size(16.dp))
                    }) else null
                )
            }
        }
    }
}

@Composable
fun ContactInfoCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FBF5)),
        elevation = CardDefaults.cardElevation(0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF1B5E38).copy(alpha = 0.3f), RoundedCornerShape(16.dp))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(Color(0xFF1B5E38).copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Info,
                    contentDescription = null,
                    tint = Color(0xFF1B5E38),
                    modifier = Modifier.size(22.dp)
                )
            }
            Column {
                Text(
                    text = "معلومات التواصل",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Color(0xFF1B5E38)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "سيتم استخدام معلومات حسابك للتواصل مع المشترين تلقائياً",
                    fontSize = 11.sp,
                    color = Color(0xFF2E7D52)
                )
            }
        }
    }
}
