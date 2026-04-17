package com.example.mymusic.framework.bottommenu

sealed class NavRoute(val route: String) {
    data object Home : NavRoute("home")
    data object Search : NavRoute("search")
    data object Library : NavRoute("library")
    data object Profile : NavRoute("profile")
}
