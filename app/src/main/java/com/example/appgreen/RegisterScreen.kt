package com.example.appgreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appgreen.ui.theme.GreenPrimary
import com.example.appgreen.ui.theme.TextPrimary
import com.example.appgreen.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    viewModel: RegisterViewModel = viewModel(),
    onLoginClick: () -> Unit = {}
) {
    val scrollState = rememberScrollState()
    var expanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color.White,
            contentWindowInsets = WindowInsets.ime
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .imePadding()
                    .verticalScroll(scrollState)
            ) {
                HeaderSection()

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(y = (-24).dp),
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
                    ) {

                        Text(
                            text = "إنشاء حساب جديد",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Right
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "انضم إلى مجتمع التشجير الجزائري",
                            fontSize = 13.sp,
                            color = TextSecondary,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Right
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(text = "نوع الحساب", fontWeight = FontWeight.SemiBold)

                        Spacer(modifier = Modifier.height(12.dp))

                        AccountTypeGrid(
                            selected = viewModel.selectedAccountType,
                            onSelected = { viewModel.selectedAccountType = it }
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        CustomTextField(
                            value = viewModel.fullName,
                            onValueChange = { viewModel.fullName = it },
                            placeholder = "الاسم الكامل",
                            icon = Icons.Default.Person
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        CustomTextField(
                            value = viewModel.phone,
                            onValueChange = { viewModel.phone = it },
                            placeholder = "05XX XX XX XX",
                            icon = Icons.Default.Phone,
                            keyboardType = KeyboardType.Phone
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // ================= DROPDOWN =================
                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {
                            OutlinedTextField(
                                value = viewModel.wilaya,
                                onValueChange = {},
                                readOnly = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(
                                        ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                        true
                                    ),
                                placeholder = { Text("اختر الولاية") },
                                leadingIcon = {
                                    Icon(Icons.Default.LocationOn, null, tint = GreenPrimary)
                                },
                                trailingIcon = {
                                    Icon(
                                        if (expanded)
                                            Icons.Default.KeyboardArrowUp
                                        else
                                            Icons.Default.KeyboardArrowDown,
                                        null,
                                        tint = GreenPrimary
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = textFieldColors()
                            )

                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = {
                                    expanded = false
                                    searchQuery = ""
                                },
                                modifier = Modifier
                                    .heightIn(max = 300.dp)
                                    .background(Color.White)
                            ) {

                                // 🔍 Search field
                                OutlinedTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    placeholder = { Text("ابحث عن ولايتك...") },
                                    leadingIcon = {
                                        Icon(Icons.Default.Search, null, tint = GreenPrimary)
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = textFieldColors(),
                                    singleLine = true
                                )

                                HorizontalDivider()

                                val filtered = wilayas.filter {
                                    it.contains(searchQuery)
                                }

                                if (filtered.isEmpty()) {
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                "لا توجد نتائج",
                                                modifier = Modifier.fillMaxWidth(),
                                                textAlign = TextAlign.Center
                                            )
                                        },
                                        onClick = {}
                                    )
                                } else {
                                    filtered.forEachIndexed { index, wilaya ->

                                        val isSelected = viewModel.wilaya == wilaya

                                        DropdownMenuItem(
                                            text = {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(vertical = 6.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {

                                                    Box(
                                                        modifier = Modifier
                                                            .size(10.dp)
                                                            .background(
                                                                color = if (isSelected)
                                                                    GreenPrimary
                                                                else
                                                                    Color(0xFFE0E0E0),
                                                                shape = RoundedCornerShape(50)
                                                            )
                                                    )

                                                    Spacer(modifier = Modifier.width(10.dp))

                                                    Text(
                                                        text = wilaya,
                                                        fontSize = 14.sp,
                                                        fontWeight = if (isSelected)
                                                            FontWeight.Bold
                                                        else FontWeight.Normal,
                                                        color = if (isSelected)
                                                            GreenPrimary
                                                        else Color(0xFF1C1C1E)
                                                    )
                                                }
                                            },
                                            onClick = {
                                                viewModel.wilaya = wilaya
                                                expanded = false
                                                searchQuery = ""
                                            },
                                            modifier = Modifier.background(
                                                if (isSelected)
                                                    Color(0xFFE8F5E9)
                                                else Color.Transparent
                                            )
                                        )

                                        if (index < filtered.lastIndex) {
                                            HorizontalDivider(
                                                modifier = Modifier.padding(horizontal = 12.dp),
                                                color = Color(0xFFF0F0F0)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // ================= PASSWORD =================
                        OutlinedTextField(
                            value = viewModel.password,
                            onValueChange = { viewModel.password = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("كلمة المرور") },
                            leadingIcon = { Icon(Icons.Default.Lock, null) },
                            trailingIcon = {
                                IconButton(
                                    onClick = {
                                        viewModel.isPasswordVisible =
                                            !viewModel.isPasswordVisible
                                    }
                                ) {
                                    Icon(
                                        if (viewModel.isPasswordVisible)
                                            Icons.Default.Visibility
                                        else Icons.Default.VisibilityOff,
                                        null
                                    )
                                }
                            },
                            visualTransformation = if (viewModel.isPasswordVisible)
                                VisualTransformation.None
                            else PasswordVisualTransformation(),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors()
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = { viewModel.onRegister() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GreenPrimary
                            )
                        ) {
                            Text("إنشاء الحساب", color = Color.White)
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("لديك حساب؟ ", color = TextSecondary)
                            Text(
                                "تسجيل الدخول",
                                color = GreenPrimary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { onLoginClick() }
                            )
                        }

                        viewModel.errorMessage?.let {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(it, color = Color.Red)
                        }
                    }
                }
            }
        }
    }
}