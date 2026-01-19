package co.nietodev.nectar.features.account

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.ExitToApp
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.R
import co.nietodev.nectar.features.home.components.NectarBottomBar
import co.nietodev.nectar.ui.theme.BackgroundGray
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary

@Composable
fun AccountScreen(
    onBottomItemSelected: (Int) -> Unit,
    onOptionClick: (String) -> Unit = {},
    onLogout: () -> Unit = {}
) {
    Scaffold(
        containerColor = BackgroundGray,
        bottomBar = {
            NectarBottomBar(
                selectedIndex = 4,
                onItemSelected = onBottomItemSelected
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Avatar circular
                    Image(
                        painter = painterResource(R.drawable.profile),
                        contentDescription = "Profile",
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(Modifier.width(16.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Afsar Hossen",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = textPrimary
                        )
                        Text(
                            text = "imshuvo97@gmail.com",
                            fontSize = 14.sp,
                            color = textSecondary
                        )
                    }


                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Edit profile",
                        tint = NectarGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
            ) {
                AccountOptionRow(
                    icon = Icons.Outlined.ReceiptLong,
                    label = "Orders",
                    onClick = { onOptionClick("orders") }
                )
                HorizontalDivider(color = Color(0xFFEDEDED))

                AccountOptionRow(
                    icon = Icons.Outlined.Person,
                    label = "My Details",
                    onClick = { onOptionClick("details") }
                )
                HorizontalDivider(color = Color(0xFFEDEDED))

                AccountOptionRow(
                    icon = Icons.Outlined.LocationOn,
                    label = "Delivery Address",
                    onClick = { onOptionClick("address") }
                )
                HorizontalDivider(color = Color(0xFFEDEDED))

                AccountOptionRow(
                    icon = Icons.Outlined.CreditCard,
                    label = "Payment Methods",
                    onClick = { onOptionClick("payment") }
                )
                HorizontalDivider(color = Color(0xFFEDEDED))

                AccountOptionRow(
                    icon = Icons.Outlined.LocalOffer,
                    label = "Promo Cord",
                    onClick = { onOptionClick("promo") }
                )
                HorizontalDivider(color = Color(0xFFEDEDED))

                AccountOptionRow(
                    icon = Icons.Outlined.NotificationsNone,
                    label = "Notifications",
                    onClick = { onOptionClick("notifications") }
                )
                HorizontalDivider(color = Color(0xFFEDEDED))

                AccountOptionRow(
                    icon = Icons.Outlined.HelpOutline,
                    label = "Help",
                    onClick = { onOptionClick("help") }
                )
                HorizontalDivider(color = Color(0xFFEDEDED))

                AccountOptionRow(
                    icon = Icons.Outlined.Info,
                    label = "About",
                    onClick = { onOptionClick("about") }
                )
            }


            Spacer(modifier = Modifier.weight(1f))


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFFF2F3F2))
                    .clickable { onLogout() }
                    .padding(vertical = 14.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ExitToApp,
                        contentDescription = "Logout",
                        tint = NectarGreen,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Log Out",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = NectarGreen,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}


@Composable
private fun AccountOptionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = textPrimary,
            modifier = Modifier.size(22.dp)
        )

        Spacer(Modifier.width(16.dp))

        Text(
            text = label,
            fontSize = 15.sp,
            color = textPrimary,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = Icons.Outlined.KeyboardArrowRight,
            contentDescription = "Go to $label",
            tint = Color(0xFFB8B8B8),
            modifier = Modifier.size(20.dp)
        )
    }
}


