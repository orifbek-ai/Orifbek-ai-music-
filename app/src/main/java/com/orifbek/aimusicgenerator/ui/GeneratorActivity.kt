package com.orifbek.aimusicgenerator.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.orifbek.aimusicgenerator.databinding.ActivityGeneratorBinding
import com.orifbek.aimusicgenerator.network.MusicApiService
import com.orifbek.aimusicgenerator.data.MusicPreferences
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class GeneratorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGeneratorBinding
    private lateinit var apiService: MusicApiService
    private lateinit var preferences: MusicPreferences
    private var isGenerating = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGeneratorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize
        preferences = MusicPreferences(this)
        initApiService()

        // Set up UI
        setupUI()
    }

    private fun initApiService() {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openai.com/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        apiService = retrofit.create(MusicApiService::class.java)
    }

    private fun setupUI() {
        binding.btnGenerate.setOnClickListener {
            val prompt = binding.etPrompt.text.toString().trim()
            if (prompt.isNotEmpty()) {
                generateMusic(prompt)
            } else {
                Toast.makeText(this, "Iltimos, tavsif kiriting", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnClear.setOnClickListener {
            binding.etPrompt.text.clear()
        }

        // Set example prompts
        binding.chipGenre1.setOnClickListener {
            binding.etPrompt.setText("Klassik piano musiqasi")
        }

        binding.chipGenre2.setOnClickListener {
            binding.etPrompt.setText("Enerjik electronic dance music")
        }

        binding.chipGenre3.setOnClickListener {
            binding.etPrompt.setText("Tinch ambient musiqasi")
        }
    }

    private fun generateMusic(prompt: String) {
        if (isGenerating) return

        isGenerating = true
        binding.btnGenerate.isEnabled = false
        binding.progressBar.visibility = android.view.View.VISIBLE
        binding.tvStatus.text = "Muzika yaratilmoqda..."

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // Simulated API call - Replace with actual API
                val response = generateMusicFromPrompt(prompt)

                runOnUiThread {
                    binding.tvStatus.text = "Muzika tayyor!"
                    binding.tvResult.text = "Musiqani play tugmasini bosing"
                    
                    // Save to preferences
                    preferences.saveLastGenerated(prompt, response)
                    
                    // Enable play button
                    binding.btnPlay.isEnabled = true
                    binding.btnDownload.isEnabled = true
                }
            } catch (e: Exception) {
                runOnUiThread {
                    binding.tvStatus.text = "Xato: ${e.message}"
                    Toast.makeText(this@GeneratorActivity, "Xato: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            } finally {
                runOnUiThread {
                    isGenerating = false
                    binding.btnGenerate.isEnabled = true
                    binding.progressBar.visibility = android.view.View.GONE
                }
            }
        }
    }

    private suspend fun generateMusicFromPrompt(prompt: String): String {
        // This is a placeholder - Replace with actual API implementation
        // For free services, you can use:
        // - Jukebox API
        // - MuseNet
        // - Local ML models
        return "generated_music_${System.currentTimeMillis()}.wav"
    }
}
