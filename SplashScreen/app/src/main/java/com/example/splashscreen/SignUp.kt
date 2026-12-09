
package com.example.splashscreen

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class SignUp : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_first_screen_after_splash)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        val signup = findViewById<Button>(R.id.button)

        signup.setOnClickListener {

            // Read the latest values when the button is clicked
            val name = findViewById<TextInputEditText>(R.id.etName)
                .text.toString().trim()

            val email = findViewById<TextInputEditText>(R.id.etEmail)
                .text.toString().trim()

            val password = findViewById<TextInputEditText>(R.id.etPassword)
                .text.toString()

            // Validate the input
            val check = viewOnClickListner(name, email, password)

            if (check) {
                Toast.makeText(this, "Welcome!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, ThirdActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun viewOnClickListner(
        name: String,
        email: String,
        password: String
    ): Boolean {

        if (name.isEmpty()) {
            Toast.makeText(this, "Name is empty!", Toast.LENGTH_SHORT).show()
            return false
        }

        if (name != "root") {
            Toast.makeText(this, "Name mismatched!", Toast.LENGTH_SHORT).show()
            return false
        }

        if (email.isEmpty()) {
            Toast.makeText(this, "Email is empty!", Toast.LENGTH_SHORT).show()
            return false
        }

        if (email != "root@gmail.com") {
            Toast.makeText(this, "Email mismatched!", Toast.LENGTH_SHORT).show()
            return false
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Password is empty!", Toast.LENGTH_SHORT).show()
            return false
        }

        if (password != "root") {
            Toast.makeText(this, "Password mismatched!", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }
}
