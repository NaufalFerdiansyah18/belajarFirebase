package com.example.belajarfirebase

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

data class Anggota(
    val id: String,
    val nama: String,
    val kota: String,
    val usia: String,
    val hp: String,
) {
    constructor() : this("", "", "", "", "")
}