package com.univap.lume.activity

import android.content.Intent
import android.widget.EditText
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.resources.TextAppearance
import com.univap.lume.R


class ActivityAboutLicoes: AppCompatActivity() {
    private lateinit var btn_voltalicoes: Button

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aboutlicoes)
        btn_voltalicoes=findViewById<Button>(R.id.btn_voltalicoes)

        btn_voltalicoes.setOnClickListener {
            val tela_licoes=Intent(this, ActivityLicoes1::class.java)
            startActivity(tela_licoes)
        }
    }
}