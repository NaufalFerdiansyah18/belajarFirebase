package com.example.belajarfirebase

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.belajarfirebase.databinding.ActivityItemDetilBinding

class DetilAnggotaAdapter(
    val detilContext: Context,
    val layoutResId: Int,
    val detilList: List<DetilAnggota>
) : ArrayAdapter<DetilAnggota>(detilContext, layoutResId, detilList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding: ActivityItemDetilBinding
        val view: View

        if (convertView == null) {
            val layoutInflater = LayoutInflater.from(detilContext)
            binding = ActivityItemDetilBinding.inflate(layoutInflater, parent, false)
            view = binding.root
            view.tag = binding
        } else {
            view = convertView
            binding = view.tag as ActivityItemDetilBinding
        }

        val detil = detilList[position]
        binding.ouAlamat.text = detil.alamat
        binding.ouKodePos.text = detil.kodePos

        return view
    }
}