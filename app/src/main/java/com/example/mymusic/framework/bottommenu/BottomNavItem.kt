package com.example.mymusic.framework.bottommenu

import androidx.annotation.DrawableRes
import com.example.mymusic.R

data class BottomNavItem(
    val navRoute: NavRoute,
    val label: String,
    @DrawableRes val selectedIconRes: Int,
    @DrawableRes val unselectedIconRes: Int
)

val bottomNavItems = listOf(
    BottomNavItem(
        navRoute = NavRoute.Home,
        label = "Home",
        selectedIconRes = R.drawable.icon_home_selected,
        unselectedIconRes = R.drawable.icon_home_unselected
    ),
    BottomNavItem(
        navRoute = NavRoute.Search,
        label = "Search",
        selectedIconRes = R.drawable.icon_search_selected,
        unselectedIconRes = R.drawable.icon_search_unselected
    ),
    BottomNavItem(
        navRoute = NavRoute.Library,
        label = "Library",
        selectedIconRes = R.drawable.icon_library_selected,
        unselectedIconRes = R.drawable.icon_library_unselected
    ),
    BottomNavItem(
        navRoute = NavRoute.Profile,
        label = "Profile",
        selectedIconRes = R.drawable.icon_profile_selected,
        unselectedIconRes = R.drawable.icon_profile_unselected
    )
)
