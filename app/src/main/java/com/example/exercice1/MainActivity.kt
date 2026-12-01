package com.example.exercice1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val titre = findViewById<EditText>(R.id.titre)
        val prix = findViewById<EditText>(R.id.prix)
        val admin = findViewById<CheckBox>(R.id.admin)

        val btnCreer = findViewById<Button>(R.id.btnCreate)
        val btnAnnuler = findViewById<Button>(R.id.btnCancel)

        btnAnnuler.setOnClickListener {
            titre.text.clear()
            prix.text.clear()
            admin.isChecked = false
        }

        var name = "bouchra"
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("name", "Bouchra")
        startActivity(intent)

        btnCreer.setOnClickListener {

            val nomProduit = titre.text.toString()
            val prixProduit = prix.text.toString()
            val estAdmin = admin.isChecked

            if (nomProduit.isEmpty() || prixProduit.isEmpty()) {
                Toast.makeText(this, "Remplir les champs",
                    Toast.LENGTH_SHORT).show()
            } else {

                val intent = Intent(this, SecondActivity::class.java)

                intent.putExtra("nom", nomProduit)
                intent.putExtra("prix", prixProduit)
                intent.putExtra("admin", estAdmin)

                startActivity(intent)
            }
        }
    }
}