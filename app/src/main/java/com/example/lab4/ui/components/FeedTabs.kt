package com.example.lab4.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FeedTabs(
    tabs: List<String>,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        tabs.forEach { tab ->
            Text(
                text = tab,
                modifier = Modifier.clickable { onTabSelected(tab) },
                color = if (tab == selectedTab) Color(0xFF242424) else Color(0xFF999999),
                fontSize = 13.sp,
                fontWeight = if (tab == selectedTab) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}
