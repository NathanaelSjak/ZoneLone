package edu.bluejack24_1.zonelone.activities

sealed class Screens (val screen: String) {
    data object Home: Screens("home")
    data object Story: Screens("story")
    data object Ambience: Screens("ambience")
    data object Profile: Screens("profile")
}