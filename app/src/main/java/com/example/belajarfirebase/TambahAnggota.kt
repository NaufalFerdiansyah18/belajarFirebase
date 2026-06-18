package com.example.belajarfirebase

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.belajarfirebase.databinding.ActivityTambahDetilBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class TambahAnggota : AppCompatActivity() {
    private lateinit var detilList: MutableList<DetilAnggota>
    private lateinit var ref: DatabaseReference
    private lateinit var binding: ActivityTambahDetilBinding
    private lateinit var adapter: DetilAnggotaAdapter

    companion object {
        const val EXTRA_ID = "extra_id"
        const val EXTRA_NAMA = "extra_nama"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahDetilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val id = intent.getStringExtra(EXTRA_ID)
        val nama = intent.getStringExtra(EXTRA_NAMA)

        if (id == null) {
            Toast.makeText(this, "ID Anggota tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Tampilkan nama anggota di judul
        binding.txtJudulDetil.text = "Detail Anggota: $nama"

        detilList = mutableListOf()
        // Inisialisasi adapter sekali saja
        adapter = DetilAnggotaAdapter(this, R.layout.activity_item_detil, detilList)
        binding.lvTambahDetil.adapter = adapter

        ref = FirebaseDatabase.getInstance().getReference("detil anggota").child(id)

        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                detilList.clear() // Selalu bersihkan list terlebih dahulu
                if (snapshot.exists()) {
                    for (a in snapshot.children) {
                        val detil = a.getValue(DetilAnggota::class.java)
                        if (detil != null) {
                            detilList.add(detil)
                        }
                    }
                }
                adapter.notifyDataSetChanged() // Beritahu adapter data telah berubah
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@TambahAnggota, "Gagal memuat data: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })

        binding.btnTambahDetil.setOnClickListener {
            simpanDetil()
        }
    }

    private fun simpanDetil() {
        val alamat = binding.edtAlamat.text.toString().trim()
        val kodePos = binding.edtKodePos.text.toString().trim()

        if (alamat.isEmpty()) {
            binding.edtAlamat.error = "Isi alamat terlebih dahulu"
            return
        }
        if (kodePos.isEmpty()) {
            binding.edtKodePos.error = "Isi kode pos terlebih dahulu"
            return
        }

        val detilId = ref.push().key

        if (detilId != null) {
            val detil = DetilAnggota(detilId, alamat, kodePos)

            ref.child(detilId).setValue(detil).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(applicationContext, "Informasi tambahan berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                    // Bersihkan form setelah input berhasil
                    binding.edtAlamat.setText("")
                    binding.edtKodePos.setText("")
                } else {
                    Toast.makeText(applicationContext, "Gagal menyimpan data", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}