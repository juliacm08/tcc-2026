package com.univap.lume.activity

import android.content.Intent
import android.widget.EditText
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.univap.lume.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.univap.lume.model.InformacoesTea
import android.widget.Toast
import com.univap.lume.MainActivity

class ActivityMapearTea: AppCompatActivity() {
    private lateinit var txt_mensagem6: TextView
    private lateinit var txt_mensagem7: TextView
    private lateinit var txt_mensagem8: TextView
    private lateinit var edt_nivel: EditText
    private lateinit var edt_gostos: EditText
    private lateinit var btn_confirma_mt: Button
    // Set do xml e dos itens dele correspondente a classe ActivityMapearTea
    override fun onCreate(savedInstanceState:Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(com.univap.lume.R.layout.activity_mapeartea)

        txt_mensagem6=findViewById<TextView>(R.id.txt_mensagem6)
        txt_mensagem7=findViewById<TextView>(R.id.txt_mensagem7)
        txt_mensagem8=findViewById<TextView>(R.id.txt_mensagem8)
        edt_nivel=findViewById<EditText>(R.id.edt_nivel)
        edt_gostos=findViewById<EditText>(R.id.edt_gostos)
        btn_confirma_mt=findViewById<Button>(R.id.btn_confirma_mt)

        //Chamada da função mapeamentoTea
        btn_confirma_mt.setOnClickListener {
            mapeamentoTea()
        }
    }
    //Função privada para validar os campos nivel e gosto
    private fun mapeamentoTea(){
        val nivel = edt_nivel.text.toString().trim()
        val gostos = edt_gostos.text.toString().trim()
        val nivel_valor = nivel.toDouble()

        // Validações
        if(nivel_valor != 1.00 && nivel_valor!=2.00&& nivel_valor != 3.00){
            edt_nivel.error = "Insira um nível entre 1 e 3:"
            edt_nivel.requestFocus()
            return
        }
        if(gostos.isBlank()){
            edt_gostos.error = "Insira ao menos um gosto pessoal ou hiperfoco"
            edt_gostos.requestFocus()
            return
        }

        btn_confirma_mt.isEnabled = false

        // Pega o ID do usuário logado
        val idUsuario = FirebaseAuth.getInstance().currentUser?.uid

        if(idUsuario.isNullOrEmpty()){
            Toast.makeText(this, "Erro: usuário não encontrado", Toast.LENGTH_SHORT).show()
            btn_confirma_mt.isEnabled = true
            return
        }

        // Monta o objeto
        val informacoesTea = InformacoesTea(
            id_usuario = idUsuario,
            nivel_tea = nivel,
            hiperfocos_gostos = gostos
        )

        // Salva no Firebase
        val referencia = FirebaseDatabase.getInstance().getReference("informacoes_tea")
        referencia.child(idUsuario).setValue(informacoesTea)
            .addOnSuccessListener {
                Toast.makeText(this, "Informações salvas!", Toast.LENGTH_SHORT).show()
                val tela_main= Intent(this, MainActivity::class.java)
                startActivity(tela_main)
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Erro ao salvar: ${it.message}", Toast.LENGTH_SHORT).show()
                btn_confirma_mt.isEnabled = true
            }
    }
}