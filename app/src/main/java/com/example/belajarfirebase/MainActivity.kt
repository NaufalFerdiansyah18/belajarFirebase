package com.example.belajarfirebase

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.belajarfirebase.databinding.ActivityMainBinding
import com.google.firebase.database.*

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var ref: DatabaseReference
    private lateinit var anggotaList: MutableList<Anggota>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ref = FirebaseDatabase.getInstance().getReference("anggota")

        binding.btnSimpan.setOnClickListener(this)
        anggotaList = mutableListOf()

        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    anggotaList.clear()
                    for (a in snapshot.children) {
                        val anggota = a.getValue(Anggota::class.java)
                        if (anggota != null) {
                            anggotaList.add(anggota)
                        }
                    }

                    val adapter = AnggotaAdapter(this@MainActivity,
                        R.layout.activity_item_anggota, anggotaList)
                    binding.lvHasil.adapter = adapter
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@MainActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })

        binding.lvHasil.setOnItemClickListener { _, _, position, _ ->
            val anggota = anggotaList[position]
            val intent = Intent(this, TambahAnggota::class.java)
            intent.putExtra(TambahAnggota.EXTRA_ID, anggota.id)
            intent.putExtra(TambahAnggota.EXTRA_NAMA, anggota.nama)
            startActivity(intent)
        }
    }

    override fun onClick(v: View?) {
        if (v?.id == binding.btnSimpan.id) {
            simpanData()
        }
    }

    private fun simpanData() {
        val nama = binding.edtNama.text.toString().trim()
        val hp = binding.edtNoHp.text.toString().trim()
        val usia = binding.edtUsia.text.toString().trim()
        val kota = binding.edtKota.text.toString().trim()

        if (nama.isEmpty() || hp.isEmpty() || usia.isEmpty() || kota.isEmpty()) {
            Toast.makeText(this, "Isi data secara lengkap tidak boleh kosong",
                Toast.LENGTH_SHORT)
                .show()
            return
        }

        val anggotaId = ref.push().key
        if (anggotaId != null) {
            val anggota = Anggota(anggotaId, nama, kota, usia, hp)
            ref.child(anggotaId).setValue(anggota).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(applicationContext, "Data berhasil ditambahkan",
                        Toast.LENGTH_SHORT)
                        .show()
                    binding.edtNama.text.clear()
                    binding.edtNoHp.text.clear()
                    binding.edtUsia.text.clear()
                    binding.edtKota.text.clear()
                } else {
                    Toast.makeText(applicationContext, "Gagal: ${task.exception?.message}",
                        Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }
}
