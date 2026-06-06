package com.univap.lume.activity


import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.univap.lume.MainActivity
import com.univap.lume.R


class ActivityLogin: AppCompatActivity() {
        private lateinit var edt_SenhaLogin: EditText
        private lateinit var edt_EmailLogin: EditText
        private lateinit var btn_login2: Button
        private lateinit var mAuth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        mAuth = FirebaseAuth.getInstance()
        edt_EmailLogin=findViewById<EditText>(R.id.edt_EmailLogin)
        edt_SenhaLogin=findViewById<EditText>(R.id.edt_SenhaLogin)
        btn_login2=findViewById<Button>(R.id.btn_login2)

        btn_login2.setOnClickListener {
            fazerLogin()
        }

    }
    private fun fazerLogin(){
        val email=edt_EmailLogin.text.toString().trim()
        val senha=edt_SenhaLogin.text.toString().trim()
        if(email.isEmpty()||!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            edt_EmailLogin.error="Email Inválido"
            edt_EmailLogin.requestFocus()
            return
        }
        if(senha.isBlank()){
            edt_SenhaLogin.error="Digite sua Senha"
            edt_SenhaLogin.requestFocus()
            return
        }
        btn_login2.isEnabled = false
        mAuth.signInWithEmailAndPassword(email, senha)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Login com sucesso!
                    Toast.makeText(this, "Bem-vindo!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish() // Fecha a tela de login para não voltar nela no "back"
                } else {
                    // Falha no login (usuário não existe ou senha errada)
                    btn_login2.isEnabled = true
                    Toast.makeText(this, "Erro: Usuário ou senha incorretos", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }