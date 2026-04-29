package com.example.lab_7

sealed class RecyclerViewItem {
    data class Header(val title: String) : RecyclerViewItem()
    data class Content(
        val id: Int,
        val title: String,
        val description: String,
        val iconRes: Int = R.drawable.ic_code
    ) : RecyclerViewItem()
}
