package co.nietodev.nectar.features.filters

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import co.nietodev.nectar.ui.components.NectarButton
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary

@Composable
fun FiltersScreen(
    onClose: () -> Unit,
    onApplyFilters: () -> Unit = {}
) {
    val categoryOptions = listOf("Eggs", "Noodles & Pasta", "Chips & Crisps", "Fast Food")
    val brandOptions = listOf("Individual Collection", "Cocola", "Ifad", "Kazi Farms")


    val categoryState = remember {
        mutableStateMapOf<String, Boolean>().apply {
            categoryOptions.forEachIndexed { index, label ->
                this[label] = index == 0   // solo Eggs
            }
        }
    }
    val brandState = remember {
        mutableStateMapOf<String, Boolean>().apply {
            brandOptions.forEachIndexed { index, label ->
                this[label] = (label == "Cocola")
            }
        }
    }

    Scaffold(
        containerColor = Color.White
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close",
                        tint = textPrimary
                    )
                }

                Text(
                    text = "Filters",
                    modifier = Modifier.align(Alignment.Center),
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textPrimary
                )
            }

            // Contenido scrollable
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Categories
                Text(
                    text = "Categories",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textPrimary
                )
                Spacer(Modifier.height(12.dp))

                categoryOptions.forEach { label ->
                    FilterOptionRow(
                        label = label,
                        checked = categoryState[label] == true,
                        onCheckedChange = { categoryState[label] = it }
                    )
                }

                Spacer(Modifier.height(24.dp))

                // Brand
                Text(
                    text = "Brand",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textPrimary
                )
                Spacer(Modifier.height(12.dp))

                brandOptions.forEach { label ->
                    FilterOptionRow(
                        label = label,
                        checked = brandState[label] == true,
                        onCheckedChange = { brandState[label] = it }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Botón "Apply Filter"
            NectarButton(
                text = "Apply Filter",
                onClick = {

                    onApplyFilters()
                    onClose()
                }
            )
        }
    }
}

@Composable
private fun FilterOptionRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = NectarGreen,
                checkmarkColor = Color.White,
                uncheckedColor = textSecondary
            )
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = label,
            fontSize = 14.sp,
            color = textPrimary
        )
    }
}

