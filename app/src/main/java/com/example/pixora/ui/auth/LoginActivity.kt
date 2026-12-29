package com.example.pixora.ui.auth


import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.pixora.MainActivity
import com.example.pixora.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth
import kotlin.jvm.java
import androidx.core.content.edit
import com.example.pixora.ui.StoryViewActivity

class LoginActivity: AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth = FirebaseAuth.getInstance()

        binding.Login.setOnClickListener {
            val email = binding.Email.text.toString()
            val password = binding.Password.text.toString()

            val emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
            if (!email.matches(emailPattern.toRegex())) {
                Toast.makeText(this, "Invalid email address", Toast.LENGTH_SHORT).show()
            } else if (password.length < 6) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
            } else {
                firebaseAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this@LoginActivity) { task ->
                        if (task.isSuccessful) {
                            // ✅ Save login status in SharedPreferences
                            val sharedPreferences = getSharedPreferences("login", MODE_PRIVATE)
                            sharedPreferences.edit {
                                putBoolean("loginStatus", true)  // Set loginStatus to true
                            }

                            // ✅ Redirect to MainActivity
                            val intent = Intent(this, StoryViewActivity::class.java)
                            startActivity(intent)
                            finish()
                        } else {
                            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }


        binding.tvSignUp.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)

            finish()
        }

    }


}
