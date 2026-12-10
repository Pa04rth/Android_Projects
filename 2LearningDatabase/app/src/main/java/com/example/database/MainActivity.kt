package com.example.database

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch
import network.RetrofitClient
import network.SigninRequest
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signin = findViewById<Button>(R.id.simbutton)

        signin.setOnClickListener {

            val email = findViewById<TextInputEditText>(R.id.etMail)
                .text.toString().trim()

            val password = findViewById<TextInputEditText>(R.id.password)
                .text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                signin.isEnabled = false

                try {
                    val response = RetrofitClient.api.signIn(
                        SigninRequest(email, password)
                    )

                    if (response.isSuccessful) {

                        val result = response.body()!!

                        val intent = Intent(this@MainActivity, SignedIn::class.java)

                        intent.putExtra("USER_NAME", result.user.name)
                        intent.putExtra("TOKEN", result.token)
                        startActivity(intent)
                        finish()

                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Invalid email or password",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(
                        this@MainActivity,
                        "Connection error: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                } finally {
                    signin.isEnabled = true
                }
            }
        }
        findViewById<Button>(R.id.newuserbutton).setOnClickListener {
            startActivity(Intent(this, SignUp::class.java))
        }

    }
}