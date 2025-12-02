package com.example.passwordstrengthapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.passwordstrengthapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnVerificarSenha.setOnClickListener {
            startActivity(Intent(this, VerificarSenhaActivity::class.java))
        }

        binding.btnGerarSenha.setOnClickListener {
            startActivity(Intent(this, GerarSenhaActivity::class.java))
        }
    }
}
