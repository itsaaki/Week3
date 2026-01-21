package com.example.week3

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import javax.security.auth.login.LoginException

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var btnLogin: Button;
    lateinit var btnCancel: Button;
    lateinit var txtUser: EditText;
    lateinit var txtPassword: EditText;
    lateinit var txtLogin: TextView;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Toast.makeText(this, "Login Successful", Toast.LENGTH_LONG).show()
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnLogin = findViewById(R.id.btnLogin)
        btnCancel = findViewById(R.id.btnCancel)
        btnLogin.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btnLogin -> {
                if ((txtUser.text.toString() == "Swin") && (txtPassword.text.toString() == "123")) {
                    val intent = Intent(this, TestActivity::class.java)
                    startActivity(intent)

                } else
                    Toast.makeText(this, "Not Correct", Toast.LENGTH_LONG).show()
            }
        }
    }
}
