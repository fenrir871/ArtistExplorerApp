package com.example.week7_nomor2.ui.routing

import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.example.week7_nomor2.ui.view.AlbumDetails
import com.example.week7_nomor2.ui.view.AppMusicView
import com.example.week7_nomor2.ui.view.ErrorScreen

sealed class RouteDest(val path: String) {
    object List : RouteDest("list")
    object Detail : RouteDest("detail/{id}/{title}") {
        fun forAlbum(id: String, title: String) = "detail/${Uri.encode(id)}/${Uri.encode(title)}"
    }
    object Error : RouteDest("error")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavAlternate() {
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val currentRoute = entry?.destination?.route ?: ""

    val argTitle = entry?.arguments?.getString("title")
    val isError = currentRoute.startsWith("error")
    val titleText = when {
        argTitle != null -> argTitle
        currentRoute.startsWith("detail") -> "Album"
        currentRoute.startsWith("list") -> "Artists"
        isError -> "Error"
        else -> "My Music"
    }

    val topBarColors = if (isError) {
        TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2B0000))
    } else {
        TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF111111))
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = titleText, color = Color(0xFFe0c07a)) },
                colors = topBarColors,
                navigationIcon = {
                    if (nav.previousBackStackEntry != null && (currentRoute.startsWith("detail") || isError)) {
                        IconButton(onClick = { nav.navigateUp() }) {
                            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = nav,
            startDestination = RouteDest.List.path,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(RouteDest.List.path) {
                AppMusicView(
                    onAlbumClick = { id: String, title: String ->
                        Log.d("AppNavAlternate", "onAlbumClick -> id='$id' title='$title'")
                        nav.navigate(RouteDest.Detail.forAlbum(id, title))
                    }
                )
            }

            composable(
                RouteDest.Detail.path,
                arguments = listOf(
                    navArgument("id") { type = NavType.StringType },
                    navArgument("title") { type = NavType.StringType }
                )
            ) { backEntry ->
                val id = backEntry.arguments?.getString("id") ?: ""
                AlbumDetails(albumId = id)
            }

            composable(RouteDest.Error.path) {
                ErrorScreen(
                    message = "Error: Tidak ada koneksi internet.",
                    onRetry = { nav.navigate(RouteDest.List.path) }
                )
            }
        }
    }
}
