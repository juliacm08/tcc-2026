package com.univap.lume.activity

import android.content.Intent
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.univap.lume.R
import java.util.Locale

class ActivityU3L3EX3 : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var txtExplicacao33: TextView

    private lateinit var btnPai: Button
    private lateinit var btnMae: Button
    private lateinit var btnPao: Button
    private lateinit var btnDia: Button
    private lateinit var btnRua: Button
    private lateinit var btnSol: Button
    private lateinit var btnVerificar322: Button

    private lateinit var edtPai: EditText
    private lateinit var edtMae: EditText
    private lateinit var edtPao: EditText
    private lateinit var edtDia: EditText
    private lateinit var edtRua: EditText
    private lateinit var edtSol: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_unidade3licao3ex2_2)

        tts = TextToSpeech(this, this)
        tts.setSpeechRate(0.8f)

        txtExplicacao33 = findViewById(R.id.txtExplicacao44)

        btnPai = findViewById(R.id.btnPai)
        btnMae = findViewById(R.id.btnMae)
        btnPao = findViewById(R.id.btnPao)
        btnDia = findViewById(R.id.btnDia)
        btnRua = findViewById(R.id.btnRua)
        btnSol = findViewById(R.id.btnSol)

        btnVerificar322 = findViewById(R.id.btnVerificar322)

        edtPai = findViewById(R.id.edtPai)
        edtMae = findViewById(R.id.edtMae)
        edtPao = findViewById(R.id.edtPao)
        edtDia = findViewById(R.id.edtDia)
        edtRua = findViewById(R.id.edtRua)
        edtSol = findViewById(R.id.edtSol)

        btnPai.setOnClickListener { falar("Pai") }
        btnMae.setOnClickListener { falar("Mãe") }
        btnPao.setOnClickListener { falar("Pão") }
        btnDia.setOnClickListener { falar("Dia") }
        btnRua.setOnClickListener { falar("Rua") }
        btnSol.setOnClickListener { falar("Sol") }

        btnVerificar322.setOnClickListener {
            verificarExercicio()
        }
    }

    private fun verificarExercicio() {

        val pai = edtPai.text.toString().trim().lowercase()
        val mae = edtMae.text.toString().trim().lowercase()
        val pao = edtPao.text.toString().trim().lowercase()
        val dia = edtDia.text.toString().trim().lowercase()
        val rua = edtRua.text.toString().trim().lowercase()
        val sol = edtSol.text.toString().trim().lowercase()

        if (pai.isBlank() || mae.isBlank() || pao.isBlank() ||
            dia.isBlank() || rua.isBlank() || sol.isBlank()
        ) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        if (pai != "pai") {
            Toast.makeText(this, "PAI incorreto", Toast.LENGTH_SHORT).show()
            return
        }

        if (mae != "mae" && mae != "mãe") {
            Toast.makeText(this, "MÃE incorreto", Toast.LENGTH_SHORT).show()
            return
        }

        if (pao != "pao" && pao != "pão") {
            Toast.makeText(this, "PÃO incorreto", Toast.LENGTH_SHORT).show()
            return
        }

        if (dia != "dia") {
            Toast.makeText(this, "DIA incorreto", Toast.LENGTH_SHORT).show()
            return
        }

        if (rua != "rua") {
            Toast.makeText(this, "RUA incorreto", Toast.LENGTH_SHORT).show()
            return
        }

        if (sol != "sol") {
            Toast.makeText(this, "SOL incorreto", Toast.LENGTH_SHORT).show()
            return
        }

        Toast.makeText(this, "Parabéns! Tudo correto!", Toast.LENGTH_SHORT).show()

        startActivity(Intent(this, ActivityU3L3EX4::class.java))
        finish()
    }

    private fun falar(texto: String) {
        tts.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "")
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(
                Locale.Builder().setLanguage("pt").setRegion("BR").build()
            )
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                return
            }
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}