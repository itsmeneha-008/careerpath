package com.example.careerpath.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.careerpath.data.Year

@Composable
fun YearSelectionScreen(branchId: String?, onYearSelected: (String) -> Unit, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }

        Text("Which Year?", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Select your current academic year", color = Color.Gray)

        Spacer(modifier = Modifier.height(32.dp))

        Year.values().forEach { year ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable { onYearSelected(year.name) },
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Text(year.displayName, modifier = Modifier.padding(20.dp), fontWeight = FontWeight.Bold)
            }
        }
    }
}
