package com.example.domoticzwall.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.Sensors
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domoticzwall.domain.model.SmartDevice

@Composable
fun DeviceTile(
    device: SmartDevice,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor by animateColorAsState(
        targetValue = when {
            !device.isSwitchable -> Color(0xFF1E242B)
            device.isOn -> Color(0xFFFFB300)
            else -> Color(0xFF252A34)
        },
        label = "TileColor"
    )

    val contentColor = if (device.isSwitchable && device.isOn) {
        Color(0xFF121212)
    } else {
        Color(0xFFECEFF4)
    }

    val icon = when {
        !device.isSwitchable -> Icons.Rounded.Sensors
        device.type.contains("Light", ignoreCase = true) -> Icons.Rounded.Lightbulb
        else -> Icons.Rounded.PowerSettingsNew
    }

    Surface(
        modifier = modifier
            .height(160.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable(enabled = device.isSwitchable, onClick = onClick),
        color = containerColor,
        tonalElevation = 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(48.dp)
                )

                Text(
                    text = device.status.uppercase(),
                    color = contentColor.copy(alpha = 0.8f),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = device.name,
                color = contentColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 28.sp
            )
        }
    }
}
