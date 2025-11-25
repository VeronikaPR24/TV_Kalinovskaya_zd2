package com.bignerdranch.android.tv_3_1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignIn : Activity() {
    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var bb:AppCompatButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        email = findViewById(R.id.email)
        password = findViewById(R.id.password)
        bb = findViewById(R.id.login)
    }

    fun Login(view: View) {
        val email = email.text.toString().trim()
        val password = password.text.toString().trim()
        if (email.isEmpty() || password.isEmpty()) {
            showToast("Заполните все поля")
            return
        }else{
            val intent = Intent(this, QuestsActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}