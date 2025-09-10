package br.com.fichasuperheroi

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputcodinome = findViewById<EditText>(R.id.inputCodinome)
        val btncriar = findViewById<Button>(R.id.btnCriarPerfil)

        val prefs = getSharedPreferences("HeroPrefs", Context.MODE_PRIVATE)
        val savedName = prefs.getString("codinome", "")
        if (!savedName.isNullOrEmpty()) {
            inputcodinome.setText(savedName)
        }

        btncriar.setOnClickListener {
            val codinome = inputcodinome.text.toString()
            prefs.edit().putString("codinome", codinome).apply()

            val intent = Intent(this, CriacaoHeroiActivity::class.java)
            intent.putExtra("codinome", codinome)
            startActivity(intent)
        }
    }
}