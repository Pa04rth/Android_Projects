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
import network.SignupRequest

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.`activity_sign_up`)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val signup = findViewById<Button>(R.id.subutton)

        signup.setOnClickListener {

            val name = findViewById<TextInputEditText>(R.id.etName)
                .text.toString().trim()

            val email = findViewById<TextInputEditText>(R.id.etMail)
                .text.toString().trim()

            val password = findViewById<TextInputEditText>(R.id.password)
                .text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                signup.isEnabled = false

                try {
                    val response = RetrofitClient.api.signUp(
                        SignupRequest(name, email, password)
                    )

                    if (response.isSuccessful) {

                        val result = response.body()!!

                        val intent = Intent(this@SignUp, SignedIn::class.java)

                        intent.putExtra("USER_NAME", result.user.name)
                        intent.putExtra("TOKEN", result.token)

                        startActivity(intent)
                        finish()

                    } else {
                        val errorMessage = response.errorBody()?.string()

                        android.util.Log.e(
                            "SIGNUP_ERROR",
                            "HTTP ${response.code()}: $errorMessage"
                        )

                        Toast.makeText(
                            this@SignUp,
                            "Signup failed: ${response.code()} - $errorMessage",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {
                    Toast.makeText(
                        this@SignUp,
                        "Error: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                } finally {
                    signup.isEnabled = true
                }
            }
            findViewById<Button>(R.id.sibutton).setOnClickListener {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
}