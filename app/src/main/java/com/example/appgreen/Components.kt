package com.example.appgreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appgreen.ui.theme.GreenDark
import com.example.appgreen.ui.theme.GreenPrimary
import com.example.appgreen.ui.theme.SandyBeige

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun textFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = GreenDark,
    unfocusedBorderColor = Color(0xFFE0E0E0),
    focusedContainerColor = Color(0xFFE2F0E6).copy(alpha = 0.3f),
    unfocusedContainerColor = Color(0xFFE2F0E6).copy(alpha = 0.15f),
    focusedTextColor = Color(0xFF1C1C1E),
    unfocusedTextColor = Color(0xFF1C1C1E),
    focusedPlaceholderColor = Color(0xFF8E8E93),
    unfocusedPlaceholderColor = Color(0xFF8E8E93),
    focusedLeadingIconColor = GreenDark,
    unfocusedLeadingIconColor = Color(0xFF8E8E93),
    focusedTrailingIconColor = GreenDark,
    unfocusedTrailingIconColor = Color(0xFF8E8E93),
    cursorColor = GreenDark
)

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(text = placeholder) },
        leadingIcon = { Icon(imageVector = icon, contentDescription = null) },
        shape = RoundedCornerShape(12.dp),
        colors = textFieldColors(),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}

@Composable
fun AccountTypeGrid(
    selected: String,
    onSelected: (String) -> Unit
) {
    val types = listOf(
        Pair("مشتل", Icons.Default.Forest),
        Pair("فلاح", Icons.Default.Grass),
        Pair("مؤسسة", Icons.Default.Business),
        Pair("متطوع", Icons.Default.Favorite)
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AccountTypeButton(
                label = types[0].first,
                icon = types[0].second,
                isSelected = selected == types[0].first,
                onSelected = onSelected,
                modifier = Modifier.weight(1f)
            )
            AccountTypeButton(
                label = types[1].first,
                icon = types[1].second,
                isSelected = selected == types[1].first,
                onSelected = onSelected,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AccountTypeButton(
                label = types[2].first,
                icon = types[2].second,
                isSelected = selected == types[2].first,
                onSelected = onSelected,
                modifier = Modifier.weight(1f)
            )
            AccountTypeButton(
                label = types[3].first,
                icon = types[3].second,
                isSelected = selected == types[3].first,
                onSelected = onSelected,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun AccountTypeButton(
    label: String,
    icon: ImageVector,
    isSelected: Boolean,
    onSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (isSelected) GreenDark else Color(0xFFE0E0E0)
    val bgColor = if (isSelected) Color(0xFFE8F5E9) else SandyBeige
    OutlinedButton(
        onClick = { onSelected(label) },
        modifier = modifier.height(96.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = bgColor
        ),
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = borderColor
        )
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        if (isSelected) GreenDark.copy(0.12f) else Color(0xFFF0F0F0),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isSelected) GreenDark else Color(0xFF8E8E93),
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                color = if (isSelected) GreenDark else Color(0xFF48484A),
                fontSize = 13.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}