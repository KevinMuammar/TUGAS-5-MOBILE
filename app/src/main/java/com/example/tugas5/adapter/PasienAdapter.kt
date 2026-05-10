package com.example.tugas5.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tugas5.databinding.ItemPasienBinding
import com.example.tugas5.model.Pasien

class PasienAdapter : ListAdapter<Pasien, PasienAdapter.PasienViewHolder>(PasienDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasienViewHolder {
        val binding = ItemPasienBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PasienViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PasienViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class PasienViewHolder(
        private val binding: ItemPasienBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(pasien: Pasien) {
            binding.apply {
                tvNama.text = pasien.nama
                tvTanggalLahir.text = pasien.tanggalLahir
                tvAlamat.text = pasien.alamat
                tvNoTelepon.text = pasien.noTelepon
                tvJenisKelamin.text = pasien.jenisKelamin
            }
        }
    }

    class PasienDiffCallback : DiffUtil.ItemCallback<Pasien>() {
        override fun areItemsTheSame(oldItem: Pasien, newItem: Pasien): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Pasien, newItem: Pasien): Boolean {
            return oldItem == newItem
        }
    }
}
