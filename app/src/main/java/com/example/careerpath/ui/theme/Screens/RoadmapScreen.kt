package com.example.careerpath.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.careerpath.data.ROADMAP_DATA
import com.example.careerpath.ui.theme.components.SkillCard

@Composable
fun RoadmapScreen(branchId: String?, year: String?, onBack: () -> Unit) {
    val branch = ROADMAP_DATA.find { it.id.name == branchId }
    val roadmap = branch?.roadmaps?.find { it.year.name == year }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }

        Text("Learning Roadmap", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text("${branch?.name} • ${roadmap?.year?.displayName}", color = Color.Gray)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(roadmap?.skills ?: emptyList()) { skill ->
                SkillCard(skill)
            }
        }
    }
}
