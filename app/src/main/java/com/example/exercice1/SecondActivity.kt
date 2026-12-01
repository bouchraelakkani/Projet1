package com.example.exercice1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        var name = intent.getStringExtra("name")

        val resultat = findViewById<TextView>(R.id.resultat)
        val nom2 = intent.getStringExtra("nom")
        val nom = intent.getStringExtra("nom")
        val prix = intent.getStringExtra("prix")
        val admin = intent.getBooleanExtra("admin", false)
// comentsfkjslfkjsf
        resultat.text = "Produit : $nom\nPrix : $prix\nAdmin : $admin"
     }
}