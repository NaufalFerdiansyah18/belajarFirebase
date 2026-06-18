package com.example.belajarfirebase

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

data class DetilAnggota(
    val id: String,
    val alamat: String,
    val kodePos: String
) {
    constructor() : this("", "", "")
}