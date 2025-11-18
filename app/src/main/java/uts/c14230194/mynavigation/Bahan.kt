package uts.c14230194.mynavigation

data class Bahan(
    val id: String,
    val nama: String,
    val imageUrl: String,
    var isInCart: Boolean = false
)