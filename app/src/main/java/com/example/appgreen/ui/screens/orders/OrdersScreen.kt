package com.example.appgreen.ui.screens.orders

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
enum class OrderType { PURCHASE, RENT }
enum class OrderStatus { PENDING, CONFIRMED, IN_PROGRESS, COMPLETED, CANCELLED }

data class Order(
    val id: String,
    val productTitle: String,
    val productImage: String,
    val sellerName: String,
    val wilaya: String,
    val type: OrderType,
    val status: OrderStatus,
    val orderDate: String,
    val quantity: Int? = null,
    val days: Int? = null,
    val unitPrice: Int,
    val totalAmount: Int,
    val commission: Int,
    val deliveryDate: String? = null
)

@Composable
fun OrdersScreen(onBackClick: () -> Unit = {}) {
    var selectedFilter by remember { mutableStateOf("الكل") }
    var selectedOrder by remember { mutableStateOf<Order?>(null) }

    val filters = listOf("الكل", "قيد الانتظار", "مؤكد", "جارٍ", "مكتمل", "ملغى")

    val orders = remember {
        listOf(
            Order(
                id = "ORD-2025-001",
                productTitle = "جرار زراعي Chery 70 HP",
                productImage = "https://images.unsplash.com/photo-1592417817098-8f3d6eb19675?w=400",
                sellerName = "مزرعة الأمل الأخضر",
                wilaya = "سطيف",
                type = OrderType.RENT,
                status = OrderStatus.IN_PROGRESS,
                orderDate = "10/06/2025",
                days = 3,
                unitPrice = 15000,
                totalAmount = 45000,
                commission = 2250,
                deliveryDate = "13/06/2025"
            ),
            Order(
                id = "ORD-2025-002",
                productTitle = "طماطم طازجة ممتازة",
                productImage = "https://images.unsplash.com/photo-1595855759920-86582396756a?w=400",
                sellerName = "فلاح البليدة",
                wilaya = "البليدة",
                type = OrderType.PURCHASE,
                status = OrderStatus.COMPLETED,
                orderDate = "05/06/2025",
                quantity = 20,
                unitPrice = 150,
                totalAmount = 3000,
                commission = 150,
                deliveryDate = "07/06/2025"
            ),
            Order(
                id = "ORD-2025-003",
                productTitle = "آلة جز العشب محترفة",
                productImage = "https://images.unsplash.com/photo-1563245372-f21724e3856d?w=400",
                sellerName = "خدمات الجزائر الزراعية",
                wilaya = "الجزائر",
                type = OrderType.RENT,
                status = OrderStatus.CONFIRMED,
                orderDate = "12/06/2025",
                days = 2,
                unitPrice = 3500,
                totalAmount = 7000,
                commission = 350,
                deliveryDate = "14/06/2025"
            ),
            Order(
                id = "ORD-2025-004",
                productTitle = "زيت زيتون بكر ممتاز",
                productImage = "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=400",
                sellerName = "مزرعة تيزي وزو",
                wilaya = "تيزي وزو",
                type = OrderType.PURCHASE,
                status = OrderStatus.PENDING,
                orderDate = "13/06/2025",
                quantity = 5,
                unitPrice = 1200,
                totalAmount = 6000,
                commission = 300
            ),
            Order(
                id = "ORD-2025-005",
                productTitle = "بذور القمح الصلب",
                productImage = "https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=400",
                sellerName = "بائع سطيف",
                wilaya = "سطيف",
                type = OrderType.PURCHASE,
                status = OrderStatus.CANCELLED,
                orderDate = "01/06/2025",
                quantity = 10,
                unitPrice = 850,
                totalAmount = 8500,
                commission = 425
            ),
        )
    }

    val filteredOrders = remember(selectedFilter) {
        when (selectedFilter) {
            "قيد الانتظار" -> orders.filter { it.status == OrderStatus.PENDING }
            "مؤكد" -> orders.filter { it.status == OrderStatus.CONFIRMED }
            "جارٍ" -> orders.filter { it.status == OrderStatus.IN_PROGRESS }
            "مكتمل" -> orders.filter { it.status == OrderStatus.COMPLETED }
            "ملغى" -> orders.filter { it.status == OrderStatus.CANCELLED }
            else -> orders
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            containerColor = Color(0xFFF5F5F0),
            topBar = { OrdersTopBar(onBackClick = onBackClick) }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                // ===== ملخص العمولات =====
                item { CommissionSummaryCard(orders) }

                // ===== فلتر الحالات =====
                item {
                    LazyRow(
                        contentPadding = PaddingValues(
                            horizontal = 16.dp, vertical = 12.dp
                        ),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filters) { filter ->
                            val isSelected = selectedFilter == filter
                            Box(
                                modifier = Modifier
                                    .background(
                                        if (isSelected) Color(0xFF1B5E38) else Color.White,
                                        RoundedCornerShape(20.dp)
                                    )
                                    .clickable { selectedFilter = filter }
                                    .padding(horizontal = 16.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    filter,
                                    color = if (isSelected) Color.White
                                    else Color(0xFF48484A),
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold
                                    else FontWeight.Normal
                                )
                            }
                        }
                    }
                }

                // ===== عدد النتائج =====
                item {
                    Text(
                        "${filteredOrders.size} طلب",
                        fontSize = 13.sp,
                        color = Color(0xFF8E8E93),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }

                // ===== قائمة الطلبات =====
                if (filteredOrders.isEmpty()) {
                    item { EmptyOrdersState() }
                } else {
                    items(filteredOrders) { order ->
                        OrderCard(
                            order = order,
                            onClick = { selectedOrder = order }
                        )
                    }
                }
            }
        }

        // ===== نافذة تفاصيل الطلب =====
        selectedOrder?.let { order ->
            OrderDetailDialog(
                order = order,
                onDismiss = { selectedOrder = null }
            )
        }
    }
}

// ===== شريط العنوان =====
@Composable
fun OrdersTopBar(onBackClick: () -> Unit) {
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
            "طلباتي",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E38),
            modifier = Modifier.weight(1f)
        )
        IconButton(onClick = {}) {
            Icon(Icons.Default.FilterList, null, tint = Color(0xFF1B5E38))
        }
    }
}

// ===== بطاقة ملخص العمولات =====
@Composable
fun CommissionSummaryCard(orders: List<Order>) {
    val totalSpent = remember(orders) {
        orders.filter { it.status == OrderStatus.COMPLETED }.sumOf { it.totalAmount }
    }
    val totalCommission = remember(orders) {
        orders.filter { it.status == OrderStatus.COMPLETED }.sumOf { it.commission }
    }
    val pendingCount = remember(orders) {
        orders.count {
            it.status == OrderStatus.PENDING ||
            it.status == OrderStatus.CONFIRMED ||
            it.status == OrderStatus.IN_PROGRESS
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B5E38)),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                "ملخص طلباتي",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                SummaryStatItem(
                    value = "$totalSpent دج",
                    label = "إجمالي الإنفاق",
                    icon = Icons.Default.ShoppingCart
                )
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(40.dp)
                        .background(Color.White.copy(0.2f))
                )
                SummaryStatItem(
                    value = "$totalCommission دج",
                    label = "عمولات مدفوعة",
                    icon = Icons.Default.Forest
                )
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(40.dp)
                        .background(Color.White.copy(0.2f))
                )
                SummaryStatItem(
                    value = "$pendingCount",
                    label = "طلب نشط",
                    icon = Icons.Default.Pending
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            // شرح العمولة
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black.copy(0.15f), RoundedCornerShape(10.dp))
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                    Icon(
                        Icons.Default.Eco, null,
                        tint = Color(0xFFD4A017),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "عمولة 5% من كل طلب تُوجَّه لتمويل حملات التشجير 🌳",
                        fontSize = 11.sp,
                        color = Color.White.copy(0.9f)
                    )
            }
        }
    }
}

@Composable
fun SummaryStatItem(value: String, label: String, icon: ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, tint = Color(0xFF80CBC4), modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.height(4.dp))
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text(label, fontSize = 10.sp, color = Color.White.copy(0.7f))
    }
}

// ===== بطاقة الطلب =====
@Composable
fun OrderCard(order: Order, onClick: () -> Unit) {
    val statusInfo = getStatusInfo(order.status)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2F0E6))
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // شريط جانبي ملون حسب الحالة
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(statusInfo.color)
            )

            Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // صورة المنتج
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(order.productImage).crossfade(true).build(),
                    contentDescription = order.productTitle,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    // عنوان + نوع الطلب
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            order.productTitle,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1C1C1E),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .background(
                                    if (order.type == OrderType.RENT)
                                        Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                    RoundedCornerShape(6.dp)
                                )
                                .padding(horizontal = 7.dp, vertical = 3.dp)
                        ) {
                            Text(
                                if (order.type == OrderType.RENT) "إيجار" else "شراء",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (order.type == OrderType.RENT)
                                    Color(0xFF1B5E38) else Color(0xFFE65100)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    // البائع والولاية
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, null,
                            tint = Color(0xFF8E8E93), modifier = Modifier.size(12.dp))
                        Text(" ${order.sellerName}",
                            fontSize = 11.sp, color = Color(0xFF8E8E93))
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Default.Place, null,
                            tint = Color(0xFF8E8E93), modifier = Modifier.size(12.dp))
                        Text(" ${order.wilaya}",
                            fontSize = 11.sp, color = Color(0xFF8E8E93))
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    // الكمية أو الأيام
                    Text(
                        if (order.type == OrderType.RENT)
                            "${order.days} أيام × ${order.unitPrice} دج"
                        else
                            "${order.quantity} وحدة × ${order.unitPrice} دج",
                        fontSize = 12.sp,
                        color = Color(0xFF48484A)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFF0F0F0))
            Spacer(modifier = Modifier.height(10.dp))

            // المجموع والعمولة والحالة
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "${order.totalAmount} دج",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E38)
                    )
                    Text(
                        "عمولة: ${order.commission} دج",
                        fontSize = 11.sp,
                        color = Color(0xFFE65100)
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    // شارة الحالة
                    Box(
                        modifier = Modifier
                            .background(
                                statusInfo.bgColor,
                                RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(statusInfo.icon, null,
                                tint = statusInfo.color,
                                modifier = Modifier.size(13.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                statusInfo.label,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = statusInfo.color
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(order.orderDate, fontSize = 11.sp, color = Color(0xFF8E8E93))
                }
            }

            // شريط تقدم الحالة
            Spacer(modifier = Modifier.height(10.dp))
            OrderProgressBar(status = order.status)
            }
        }
    }
}

// ===== شريط تقدم الطلب =====
@Composable
fun OrderProgressBar(status: OrderStatus) {
    val steps = listOf("قيد الانتظار", "مؤكد", "جارٍ", "مكتمل")
    val currentStep = when (status) {
        OrderStatus.PENDING -> 0
        OrderStatus.CONFIRMED -> 1
        OrderStatus.IN_PROGRESS -> 2
        OrderStatus.COMPLETED -> 3
        OrderStatus.CANCELLED -> -1
    }

    if (status == OrderStatus.CANCELLED) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFEF2F2), RoundedCornerShape(8.dp))
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Cancel, null,
                    tint = Color(0xFFC62828), modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("تم إلغاء الطلب", fontSize = 12.sp,
                    color = Color(0xFFC62828), fontWeight = FontWeight.Bold)
            }
        }
        return
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        // نقاط متصلة بخط سميك
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            steps.forEachIndexed { index, _ ->
                val isDone = index <= currentStep
                val isCurrent = index == currentStep
                // نقطة
                Box(
                    modifier = Modifier
                        .size(if (isCurrent) 16.dp else 12.dp)
                        .background(
                            if (isDone) Color(0xFF1B5E38) else Color(0xFFE0E0E0),
                            CircleShape
                        )
                )
                // خط
                if (index < steps.lastIndex) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(4.dp)
                            .background(
                                if (index < currentStep) Color(0xFF1B5E38)
                                else Color(0xFFE0E0E0)
                            )
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        // تسميات المراحل أسفل النقاط
        Row(modifier = Modifier.fillMaxWidth()) {
            steps.forEachIndexed { index, step ->
                val isCurrent = index == currentStep
                Text(
                    step,
                    fontSize = 10.sp,
                    color = if (index <= currentStep) Color(0xFF1B5E38)
                    else Color(0xFFBDBDBD),
                    fontWeight = if (isCurrent) FontWeight.Bold
                    else FontWeight.Normal,
                    modifier = if (index < steps.lastIndex)
                        Modifier.weight(1f) else Modifier
                )
            }
        }
    }
}

// ===== نافذة تفاصيل الطلب =====
@Composable
fun OrderDetailDialog(order: Order, onDismiss: () -> Unit) {
    val statusInfo = getStatusInfo(order.status)

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            LazyColumn(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // رقم الطلب والحالة
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("تفاصيل الطلب", fontSize = 17.sp,
                                fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                            Text(order.id, fontSize = 12.sp, color = Color(0xFF8E8E93))
                        }
                        Box(
                            modifier = Modifier
                                .background(statusInfo.bgColor, RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(statusInfo.label, fontSize = 12.sp,
                                fontWeight = FontWeight.Bold, color = statusInfo.color)
                        }
                    }
                }

                item { HorizontalDivider(color = Color(0xFFF0F0F0)) }

                // صورة وعنوان المنتج
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(order.productImage).crossfade(true).build(),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(10.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(order.productTitle, fontSize = 14.sp,
                                fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                            Text(order.sellerName, fontSize = 12.sp, color = Color(0xFF8E8E93))
                            Text(order.wilaya, fontSize = 12.sp, color = Color(0xFF8E8E93))
                        }
                    }
                }

                item { HorizontalDivider(color = Color(0xFFF0F0F0)) }

                // تفاصيل الحساب
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("تفاصيل الحساب", fontSize = 14.sp,
                            fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                        DetailRow(
                            label = if (order.type == OrderType.RENT)
                                "عدد الأيام" else "الكمية",
                            value = if (order.type == OrderType.RENT)
                                "${order.days} يوم" else "${order.quantity} وحدة"
                        )
                        DetailRow(
                            label = "سعر الوحدة",
                            value = "${order.unitPrice} دج"
                        )
                        DetailRow(
                            label = "المجموع الفرعي",
                            value = "${order.totalAmount} دج"
                        )
                        // العمولة
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFFFF8E1), RoundedCornerShape(8.dp))
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Forest, null,
                                    tint = Color(0xFFE65100),
                                    modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("عمولة التشجير (5%)",
                                    fontSize = 12.sp, color = Color(0xFFE65100))
                            }
                            Text("${order.commission} دج",
                                fontSize = 12.sp, fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100))
                        }
                        HorizontalDivider(color = Color(0xFFF0F0F0))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("الإجمالي", fontSize = 15.sp,
                                fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                            Text("${order.totalAmount + order.commission} دج",
                                fontSize = 15.sp, fontWeight = FontWeight.Bold,
                                color = Color(0xFF1B5E38))
                        }
                    }
                }

                // تاريخ الطلب والتسليم
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        DetailRow(label = "تاريخ الطلب", value = order.orderDate)
                        order.deliveryDate?.let {
                            DetailRow(label = "تاريخ التسليم", value = it)
                        }
                    }
                }

                // شريط التقدم
                item {
                    Text("حالة الطلب", fontSize = 14.sp,
                        fontWeight = FontWeight.Bold, color = Color(0xFF1C1C1E))
                    Spacer(modifier = Modifier.height(8.dp))
                    OrderProgressBar(status = order.status)
                }

                item { Spacer(modifier = Modifier.height(4.dp)) }

                // أزرار الإجراء
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (order.status == OrderStatus.PENDING) {
                            OutlinedButton(
                                onClick = onDismiss,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Color(0xFFC62828)
                                ),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp, Color(0xFFC62828)
                                )
                            ) {
                                Text("إلغاء الطلب", fontSize = 13.sp)
                            }
                        }
                        Button(
                            onClick = onDismiss,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF1B5E38)
                            )
                        ) {
                            Text("إغلاق", color = Color.White, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 13.sp, color = Color(0xFF8E8E93))
        Text(value, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1C1C1E))
    }
}

@Composable
fun EmptyOrdersState() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 60.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.ShoppingBag, null,
            tint = Color(0xFFBDBDBD), modifier = Modifier.size(64.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("لا توجد طلبات", fontSize = 16.sp,
            fontWeight = FontWeight.Bold, color = Color(0xFF8E8E93))
        Text("لم تقم بأي طلب بعد", fontSize = 13.sp, color = Color(0xFFBDBDBD))
    }
}

// ===== دالة مساعدة لمعلومات الحالة =====
data class StatusInfo(
    val label: String,
    val color: Color,
    val bgColor: Color,
    val icon: ImageVector
)

fun getStatusInfo(status: OrderStatus): StatusInfo = when (status) {
    OrderStatus.PENDING -> StatusInfo(
        "قيد الانتظار", Color(0xFFE65100), Color(0xFFFFF3E0), Icons.Default.HourglassEmpty)
    OrderStatus.CONFIRMED -> StatusInfo(
        "مؤكد", Color(0xFF1565C0), Color(0xFFE3F2FD), Icons.Default.CheckCircle)
    OrderStatus.IN_PROGRESS -> StatusInfo(
        "جارٍ", Color(0xFF6A1B9A), Color(0xFFF3E5F5), Icons.Default.Sync)
    OrderStatus.COMPLETED -> StatusInfo(
        "مكتمل", Color(0xFF1B5E38), Color(0xFFE8F5E9), Icons.Default.Done)
    OrderStatus.CANCELLED -> StatusInfo(
        "ملغى", Color(0xFFC62828), Color(0xFFFEF2F2), Icons.Default.Cancel)
}
