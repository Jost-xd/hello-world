package com.estufacontrol.app

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * Tela de login. Nesta versão de rascunho a autenticação é simulada:
 * qualquer usuário/senha preenchidos são aceitos.
 * A autenticação real (contra o servidor/backend) será implementada
 * em módulo posterior.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val editUser = findViewById<EditText>(R.id.editUser)
        val editPassword = findViewById<EditText>(R.id.editPassword)

        findViewById<android.widget.Button>(R.id.btnLogin).setOnClickListener {
            if (isFormValid(editUser.text.toString(), editPassword.text.toString())) {
                startActivity(Intent(this, DashboardActivity::class.java))
            } else {
                Toast.makeText(this, getString(R.string.login_error), Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<android.widget.Button>(R.id.btnLoginAdmin).setOnClickListener {
            if (isFormValid(editUser.text.toString(), editPassword.text.toString())) {
                startActivity(Intent(this, AdminActivity::class.java))
            } else {
                Toast.makeText(this, getString(R.string.login_error), Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun isFormValid(user: String, password: String): Boolean {
        return user.isNotBlank() && password.isNotBlank()
    }
}
