package com.example.connectifymind.ui.theme.screens.Organiser

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.example.connectifymind.navigation.ROUTE_CHAT
import com.example.connectifymind.navigation.ROUTE_CREATE_EVENT
import com.example.connectifymind.navigation.ROUTE_NOTIFICATIONS

data class OrganiserEvent(
    val id: Int,
    val title: String,
    val attendees: Int,
    val revenue: String,
    val imageUrl: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrganiserDashboardScreen(navController: NavHostController) {
    var organiserName by remember { mutableStateOf("Organiser") }
    val isPreview = LocalInspectionMode.current

    LaunchedEffect(Unit) {
        if (!isPreview) {
            try {
                val auth = FirebaseAuth.getInstance()
                val db = FirebaseFirestore.getInstance()
                val userId = auth.currentUser?.uid
                if (userId != null) {
                    db.collection("users").document(userId).get()
                        .addOnSuccessListener { document ->
                            if (document != null && document.exists()) {
                                organiserName = document.getString("name") ?: "Organiser"
                            }
                        }
                }
            } catch (e: Exception) {
                // Firebase not initialized
            }
        }
    }

    val myEvents = listOf(
        OrganiserEvent(1, "Nairobi Tech Week", 1250, "Ksh 3.1M", "https://picsum.photos/id/1/400/300"),
        OrganiserEvent(2, "Mental Health Retreat", 45, "Ksh 112k", "https://picsum.photos/id/10/400/300")
    )

    val recentJoins = listOf(
        "John Doe joined Nairobi Tech Week",
        "Alice W. joined Mental Health Retreat",
        "David O. joined Nairobi Tech Week"
    )

    val groovyGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF6A11CB), Color(0xFF2575FC))
    )

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(groovyGradient)
                    .padding(top = 48.dp, bottom = 16.dp, start = 16.dp, end = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Welcome back,", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                        Text(organiserName, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    }
                    Row {
                        IconButton(onClick = { navController.navigate(ROUTE_NOTIFICATIONS) }) {
                            Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
                        }
                        IconButton(onClick = { navController.navigate(ROUTE_CHAT) }) {
                            Icon(Icons.Default.ChatBubble, contentDescription = null, tint = Color.White)
                        }
                    }
                }
            }
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navController.navigate(ROUTE_CREATE_EVENT) },
                containerColor = Color(0xFF2575FC),
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Create Event") }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF8F9FA)),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Stats Overview
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    StatCard("Total Attendees", "1,295", Icons.Default.Groups, Modifier.weight(1f))
                    StatCard("Total Revenue", "Ksh 3.2M", Icons.Default.Payments, Modifier.weight(1f))
                }
            }

            // My Events
            item {
                Text("My Events", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(myEvents) { event ->
                        OrganiserEventCard(event)
                    }
                }
            }

            // Recent Joins / Notifications
            item {
                Text("Recent Activity", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
            }
            items(recentJoins) { activity ->
                RecentJoinItem(activity)
            }

            // Quick Actions
            item {
                Text("Quick Actions", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    ActionChip("Event Group Chats", Icons.Default.Forum) { navController.navigate(ROUTE_CHAT) }
                    ActionChip("Direct Messages", Icons.Default.Person) { navController.navigate(ROUTE_CHAT) }
                }
            }
        }
    }
}

@Composable
fun StatCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = null, tint = Color(0xFF6A11CB), modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF333333))
            Text(text = title, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun OrganiserEventCard(event: OrganiserEvent) {
    Card(
        modifier = Modifier.width(240.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            AsyncImage(
                model = event.imageUrl,
                contentDescription = null,
                modifier = Modifier.height(120.dp).fillMaxWidth().background(Color.LightGray),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(event.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Groups, contentDescription = null, size = 14.dp, tint = Color.Gray)
                    Text(" ${event.attendees} joined", fontSize = 12.sp, color = Color.Gray)
                }
                Text(event.revenue, fontSize = 14.sp, color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun Icon(icon: androidx.compose.ui.graphics.vector.ImageVector, contentDescription: String?, size: androidx.compose.ui.unit.Dp, tint: Color) {
    Icon(icon, contentDescription = contentDescription, modifier = Modifier.size(size), tint = tint)
}

@Composable
fun RecentJoinItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.PersonAdd, contentDescription = null, tint = Color(0xFF2575FC), modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, fontSize = 14.sp, color = Color.DarkGray)
    }
}

@Composable
fun ActionChip(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFF6A11CB).copy(alpha = 0.1f)
    ) {
        Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = Color(0xFF6A11CB), modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6A11CB))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OrganiserDashboardScreenPreview() {
    OrganiserDashboardScreen(navController = rememberNavController())
}
