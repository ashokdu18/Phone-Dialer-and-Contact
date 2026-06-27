package com.example.dailerdemo.myincall.ui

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CallMade
import androidx.compose.material.icons.filled.CallMissed
import androidx.compose.material.icons.filled.CallReceived
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dailerdemo.myincall.model.CallType
import com.example.dailerdemo.myincall.model.Contact
import com.example.dailerdemo.myincall.model.RecentCall
import com.example.dailerdemo.myincall.model.Routes
import com.example.dailerdemo.myincall.model.sampleContacts
import com.example.dailerdemo.myincall.model.sampleFavorites
import com.example.dailerdemo.myincall.model.sampleRecents


@Composable
fun DialerApp() {
    val navController = rememberNavController()

    Scaffold(
        topBar = {
            DialerAppBar(
                navController = navController
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Recents,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.Recents) { RecentsScreen(navController) }
            composable(Routes.Contacts) { ContactsScreen(navController) }
            composable(Routes.Favorites) { FavoritesScreen(navController) }
            composable(Routes.Dialpad) { DialpadScreen() }

            composable(Routes.Detail) { backStack ->
                val id = backStack.arguments?.getString("id")!!
                ContactDetailScreen(id)
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialerAppBar(navController: NavController) {
    val currentRoute = navController.currentBackStackEntryFlow
        .collectAsState(initial = navController.currentBackStackEntry)
        .value?.destination?.route

    val tabs = listOf(
        Routes.Recents,
        Routes.Contacts,
        Routes.Favorites,
        Routes.Dialpad
    )

    val selectedIndex = tabs.indexOf(currentRoute).coerceAtLeast(0)

    Column {
        TopAppBar(
            title = {},
            actions = {
                IconButton(onClick = { /* open search overlay */ }) {
                    Icon(Icons.Default.Search, null)
                }
                IconButton(onClick = { /* open settings overlay */ }) {
                    Icon(Icons.Default.Settings, null)
                }
            }
        )

        TabRow(selectedTabIndex = selectedIndex) {
            tabs.forEachIndexed { index, route ->
                Tab(
                    selected = selectedIndex == index,
                    onClick = {
                        navController.navigate(route) {
                            launchSingleTop = true
                            popUpTo(Routes.Recents)
                        }
                    },
                    text = { Text(route.replaceFirstChar { it.uppercase() }) }
                )
            }
        }
    }
}

@Composable
fun DialpadScreen() {
    TODO("Not yet implemented")
}

@Composable
fun DialerTab(label: String, route: String, onClick: (String) -> Unit) {
    Tab(
        selected = false,
        onClick = { onClick(route) },
        text = { Text(label) }
    )
}

@Composable
fun RecentsScreen(navController: NavController) {
    LazyColumn (){
        items(sampleRecents) { item ->
            val contact = sampleContacts.firstOrNull {
                it.id == item.contactId
            }
            if (contact != null) {
                RecentRow(
                    item = item,
                    contact = contact,
                    onClick = { /* place call */ },
                    onInfo = { navController.navigate("detail/${item.contactId}") }
                )
            }
        }
    }
}

@Composable
fun ContactsScreen(navController: NavController) {
    LazyColumn {
        items(sampleContacts) { contact ->
            ContactRow(
                contact = contact,
                onClick = { navController.navigate("detail/${contact.id}") }
            )
        }
    }
}

@Composable
fun FavoritesScreen(navController: NavController) {
    LazyVerticalGrid(columns = GridCells.Fixed(3)) {
        items(sampleFavorites) { contact ->
            FavoriteGridItem(
                contact = contact,
                onClick = { navController.navigate("detail/${contact.id}") }
            )
        }
    }
}

@Composable
fun ContactDetailScreen(contactId: String) {
    val contact = sampleContacts.first { it.id == contactId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
    ) {
//        ContactHeader(contact)
//        Spacer(Modifier.height(24.dp))
//        PrimaryActions(contact)
//        Spacer(Modifier.height(24.dp))
//        ContactInfoList(contact)
    }
}

//@Composable
//fun SearchOverlay(navController: NavController) {
//    Column(Modifier.fillMaxSize()) {
//        SearchBar(onBack = { navController.popBackStack() })
//        SearchResultsList(onSelect = { id ->
//            navController.navigate("detail/$id")
//        })
//    }
//}

@Composable
fun RecentRow(
    item: RecentCall,
    contact: Contact,
    onClick: () -> Unit,
    onInfo: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar or call-type icon
        Icon(
            imageVector = when (item.type) {
                CallType.Missed -> Icons.Default.CallMissed
                CallType.Incoming -> Icons.Default.CallReceived
                CallType.Outgoing -> Icons.Default.CallMade
            },
            contentDescription = null,
            tint = if (item.type == CallType.Missed) Color.Red else LocalContentColor.current
        )

        Spacer(Modifier.width(20.dp))

        Column(Modifier.weight(1f)) {
            Text(contact.name, style = MaterialTheme.typography.titleMedium)
            Text(
                text = "${item.type} • ${formatTimeAgo(item.timestamp)}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }

        IconButton(onClick = onInfo) {
            Icon(Icons.Default.Info, contentDescription = "Details")
        }
    }
}

@Composable
fun ContactRow(
    contact: Contact,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AvatarCircle(contact.name)

        Spacer(Modifier.width(20.dp))

        Column {
            Text(contact.name, style = MaterialTheme.typography.titleMedium)
            Text(contact.phone, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }
    }
}

@Composable
fun FavoriteGridItem(
    contact: Contact,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AvatarCircle(contact.name, size = 72.dp)
        Spacer(Modifier.height(12.dp))
        Text(
            contact.name,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun AvatarCircle(name: String, size: Dp = 48.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .background(Color(0xFF607D8B), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = name.split(" ").map { it.first() }.joinToString(""),
            color = Color.White,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

fun formatTimeAgo(timestamp: Long): String {
    val diff = System.currentTimeMillis() - timestamp
    val minutes = diff / 60000
    val hours = minutes / 60

    return when {
        minutes < 60 -> "$minutes min ago"
        hours < 24 -> "$hours hours ago"
        else -> "Yesterday"
    }
}