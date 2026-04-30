package com.example.medikart_v1

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val STGreenPrimary = Color(0xFF2E7D32)
private val STGreenDark    = Color(0xFF1B5E20)
private val STGreenLight   = Color(0xFF43A047)
private val STAccentLime   = Color(0xFFAED581)
private val STPageBg       = Brush.verticalGradient(listOf(Color(0xFFF1F8E9), Color(0xFFDCEDC8)))
private val STHeaderGrad   = Brush.verticalGradient(listOf(Color(0xFF1B5E20), Color(0xFF2E7D32)))

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onSignOut: () -> Unit,
    onAddProfilePictureClicked: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(STPageBg)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ── Header ────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(STHeaderGrad)
                    .padding(top = 36.dp, bottom = 20.dp, start = 8.dp, end = 22.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Settings",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Manage your account",
                            fontSize = 13.sp,
                            color = STAccentLime
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ── Avatar circle ─────────────────────────────────────
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .shadow(8.dp, CircleShape, ambientColor = STGreenPrimary.copy(alpha = 0.25f), spotColor = STGreenPrimary.copy(alpha = 0.25f))
                    .clip(CircleShape)
                    .background(
                        Brush.verticalGradient(listOf(Color(0xFF43A047), Color(0xFF1B5E20)))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Your Account",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = STGreenDark
            )

            Spacer(modifier = Modifier.height(28.dp))

            // ── Settings options card ─────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(20.dp),
                        ambientColor = STGreenPrimary.copy(alpha = 0.12f),
                        spotColor = STGreenPrimary.copy(alpha = 0.12f)
                    )
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
            ) {
                Column {
                    SettingsRow(
                        icon = Icons.Default.Phone,
                        iconBg = Color(0xFFE8F5E9),
                        iconTint = STGreenLight,
                        title = "Change Phone Number",
                        subtitle = "Update your registered number",
                        onClick = { /* Implement change phone number logic */ }
                    )

                    // Divider
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .height(1.dp)
                            .background(Color(0xFFF1F8E9))
                    )

                    SettingsRow(
                        icon = Icons.Default.AccountCircle,
                        iconBg = Color(0xFFE8F5E9),
                        iconTint = STGreenLight,
                        title = "Add Profile Picture",
                        subtitle = "Set or update your photo",
                        onClick = onAddProfilePictureClicked
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Sign out — separate danger card ───────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(20.dp),
                        ambientColor = Color(0xFFB71C1C).copy(alpha = 0.1f),
                        spotColor = Color(0xFFB71C1C).copy(alpha = 0.1f)
                    )
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
            ) {
                SettingsRow(
                    icon = Icons.Default.ExitToApp,
                    iconBg = Color(0xFFFFEBEE),
                    iconTint = Color(0xFFD32F2F),
                    title = "Sign Out",
                    subtitle = "You'll need to log in again",
                    titleColor = Color(0xFFD32F2F),
                    onClick = onSignOut
                )
            }
        }
    }
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    title: String,
    subtitle: String,
    titleColor: Color = Color(0xFF1B5E20),
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = titleColor
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = null,
            tint = Color.LightGray,
            modifier = Modifier
                .size(18.dp)
                // mirror the arrow to point right →
                .then(Modifier)
        )
    }
}