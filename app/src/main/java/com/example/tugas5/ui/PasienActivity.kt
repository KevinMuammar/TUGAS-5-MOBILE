package com.example.tugas5.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tugas5.adapter.PasienAdapter
import com.example.tugas5.databinding.ActivityPasienBinding
import com.example.tugas5.repository.ApiRepository
import com.example.tugas5.utils.SessionManager
import kotlinx.coroutines.launch

class PasienActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPasienBinding
    private lateinit var sessionManager: SessionManager
    private lateinit var adapter: PasienAdapter
    private val repository = ApiRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPasienBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        setupUI()
        setupRecyclerView()
        setupListeners()
        loadPasienData()
    }

    private fun setupUI() {
        binding.tvUserName.text = sessionManager.getUserName() ?: "User"
    }

    private fun setupRecyclerView() {
        adapter = PasienAdapter()
        binding.rvPasien.apply {
            layoutManager = LinearLayoutManager(this@PasienActivity)
            adapter = this@PasienActivity.adapter
        }
    }

    private fun setupListeners() {
        binding.btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }
    }

    private fun loadPasienData() {
        showLoading(true)

        lifecycleScope.launch {
            val token = sessionManager.getBearerToken()
            val result = repository.getPasien(token)

            result.onSuccess { response ->
                showLoading(false)
                val pasienList = response.data ?: emptyList()

                if (pasienList.isEmpty()) {
                    binding.tvEmpty.visibility = View.VISIBLE
                    binding.rvPasien.visibility = View.GONE
                } else {
                    binding.tvEmpty.visibility = View.GONE
                    binding.rvPasien.visibility = View.VISIBLE
                    adapter.submitList(pasienList)
                }
            }

            result.onFailure { exception ->
                showLoading(false)
                Toast.makeText(this@PasienActivity, exception.message ?: "Gagal memuat data", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showLogoutConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Apakah Anda yakin ingin logout?")
            .setPositiveButton("Ya") { _, _ ->
                performLogout()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun performLogout() {
        showLoading(true)

        lifecycleScope.launch {
            val token = sessionManager.getBearerToken()
            repository.logout(token)

            sessionManager.logout()

            showLoading(false)
            navigateToLogin()
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
