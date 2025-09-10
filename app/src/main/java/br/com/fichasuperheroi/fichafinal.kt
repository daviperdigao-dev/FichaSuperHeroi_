package br.com.fichasuperheroi

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FichaHeroiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fichafinal)

        val codinome = intent.getStringExtra("codinome")
        val alinhamento = intent.getStringExtra("alinhamento")
        val poderes = intent.getStringArrayListExtra("poderes")
        val avatarId = intent.getIntExtra("avatar", R.drawable.superhero)

        val imgFinal = findViewById<ImageView>(R.id.imgFinalAvatar)
        val textCodinome = findViewById<TextView>(R.id.textCodinome)
        val textAlinhamento = findViewById<TextView>(R.id.textAlinhamento)
        val textPoderes = findViewById<TextView>(R.id.textPoderes)

        imgFinal.setImageResource(avatarId)
        textCodinome.text = "Codinome: $codinome"
        textAlinhamento.text = "Alinhamento: $alinhamento"
        textPoderes.text = "Poderes: ${poderes?.joinToString(", ")}"
    }
}
