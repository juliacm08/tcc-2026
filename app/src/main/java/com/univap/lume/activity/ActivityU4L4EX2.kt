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

class ActivityU4L4EX2 : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech

    private lateinit var txtExplicacao42: TextView

    private lateinit var btnTelefone: Button
    private lateinit var btnEducacao: Button
    private lateinit var btnNatureza: Button
    private lateinit var btnHeroismo: Button
    private lateinit var btnFelicidade: Button
    private lateinit var btnTecnologia: Button
    private lateinit var btnUtilidade: Button
    private lateinit var btnVerificar4: Button

    private lateinit var edtTelefone: EditText
    private lateinit var edtEducacao: EditText
    private lateinit var edtNatureza: EditText
    private lateinit var edtHeroismo: EditText
    private lateinit var edtFelicidade: EditText
    private lateinit var edtTecnologia: EditText
    private lateinit var edtUtilidade: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_unidade4licao4ex2)

        tts = TextToSpeech(this, this)
        tts.setSpeechRate(0.8f)

        txtExplicacao42  = findViewById(R.id.txtExplicacao42)

        btnTelefone   = findViewById(R.id.btnTelefone)
        btnEducacao   = findViewById(R.id.btnEducacao)
        btnNatureza   = findViewById(R.id.btnNatureza)
        btnHeroismo   = findViewById(R.id.btnHeroismo)
        btnFelicidade = findViewById(R.id.btnFelicidade)
        btnTecnologia = findViewById(R.id.btnTecnologia)
        btnUtilidade  = findViewById(R.id.btnUtilidade)
        btnVerificar4 = findViewById(R.id.btnVerificar4)

        edtTelefone   = findViewById(R.id.edtTelefone)
        edtEducacao   = findViewById(R.id.edtEducacao)
        edtNatureza   = findViewById(R.id.edtNatureza)
        edtHeroismo   = findViewById(R.id.edtHeroismo)
        edtFelicidade = findViewById(R.id.edtFelicidade)
        edtTecnologia = findViewById(R.id.edtTecnologia)
        edtUtilidade  = findViewById(R.id.edtUtilidade)

        btnTelefone.setOnClickListener   { falar("Telefone") }
        btnEducacao.setOnClickListener   { falar("Educação") }
        btnNatureza.setOnClickListener   { falar("Natureza") }
        btnHeroismo.setOnClickListener   { falar("Heroísmo") }
        btnFelicidade.setOnClickListener { falar("Felicidade") }
        btnTecnologia.setOnClickListener { falar("Tecnologia") }
        btnUtilidade.setOnClickListener  { falar("Utilidade") }

        btnVerificar4.setOnClickListener {
            verificarExercicio()
        }
    }

    private fun verificarExercicio() {

        val textoTelefone   = edtTelefone.text.toString().trim()
        val textoEducacao   = edtEducacao.text.toString().trim()
        val textoNatureza   = edtNatureza.text.toString().trim()
        val textoHeroismo   = edtHeroismo.text.toString().trim()
        val textoFelicidade = edtFelicidade.text.toString().trim()
        val textoTecnologia = edtTecnologia.text.toString().trim()
        val textoUtilidade  = edtUtilidade.text.toString().trim()

        if (textoTelefone.isBlank() || textoEducacao.isBlank() || textoNatureza.isBlank() ||
            textoHeroismo.isBlank() || textoFelicidade.isBlank()  ||
            textoTecnologia.isBlank() || textoUtilidade.isBlank()) {
            Toast.makeText(this, "Preencha todos os campos do exercício", Toast.LENGTH_SHORT).show()
            return
        }

        if (textoTelefone.lowercase() != "telefone") {
            Toast.makeText(this, "A palavra TELEFONE está incorreta", Toast.LENGTH_SHORT).show()
            return
        }

        if (textoEducacao.lowercase() != "educacao" && textoEducacao.lowercase() != "educação") {
            Toast.makeText(this, "A palavra EDUCAÇÃO está incorreta", Toast.LENGTH_SHORT).show()
            return
        }

        if (textoNatureza.lowercase() != "natureza") {
            Toast.makeText(this, "A palavra NATUREZA está incorreta", Toast.LENGTH_SHORT).show()
            return
        }

        if (textoHeroismo.lowercase() != "heroismo" && textoHeroismo.lowercase() != "heroísmo") {
            Toast.makeText(this, "A palavra HEROÍSMO está incorreta", Toast.LENGTH_SHORT).show()
            return
        }

        if (textoFelicidade.lowercase() != "felicidade") {
            Toast.makeText(this, "A palavra FELICIDADE está incorreta", Toast.LENGTH_SHORT).show()
            return
        }

        if (textoTecnologia.lowercase() != "tecnologia") {
            Toast.makeText(this, "A palavra TECNOLOGIA está incorreta", Toast.LENGTH_SHORT).show()
            return
        }

        if (textoUtilidade.lowercase() != "utilidade") {
            Toast.makeText(this, "A palavra UTILIDADE está incorreta", Toast.LENGTH_SHORT).show()
            return
        }

        Toast.makeText(this, "Parabéns, suas respostas estão corretas!", Toast.LENGTH_SHORT).show()

        startActivity(Intent(this, ActivityU4L4EX3::class.java))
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