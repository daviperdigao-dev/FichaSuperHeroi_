package br.com.fichasuperheroi

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CriacaoHeroiActivity : AppCompatActivity() {

    private val avatars = listOf(
        R.drawable.batman,
        R.drawable.flash,
        R.drawable.superman

    )
    private var avatarIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criacao_heroi)

        val codinome = intent.getStringExtra("codinome") ?: ""
        val textBoasVindas = findViewById<TextView>(R.id.textBoasVindas)
        textBoasVindas.text = "Personalize o perfil de: $codinome"

        val radioAlinhamento = findViewById<RadioGroup>(R.id.radioAlinhamento)
        val poderes = listOf(
            findViewById<CheckBox>(R.id.cbVoo),
            findViewById<CheckBox>(R.id.cbForca),
            findViewById<CheckBox>(R.id.cbTelepatia),
            findViewById<CheckBox>(R.id.cbRajada),
            findViewById<CheckBox>(R.id.cbVelocidade)
        )

        val imgAvatar = findViewById<ImageView>(R.id.imgAvatar)
        imgAvatar.setOnClickListener {
            avatarIndex = (avatarIndex + 1) % avatars.size
            imgAvatar.setImageResource(avatars[avatarIndex])
        }

        val btnGerar = findViewById<Button>(R.id.btnGerarFicha)
        btnGerar.setOnClickListener {
            val alinhamentoId = radioAlinhamento.checkedRadioButtonId
            val alinhamento = findViewById<RadioButton>(alinhamentoId)?.text.toString()

            val poderesSelecionados = ArrayList<String>()
            for (cb in poderes) {
                if (cb.isChecked) poderesSelecionados.add(cb.text.toString())
            }

            val intent = Intent(this, FichaHeroiActivity::class.java)
            intent.putExtra("codinome", codinome)
            intent.putExtra("alinhamento", alinhamento)
            intent.putStringArrayListExtra("poderes", poderesSelecionados)
            intent.putExtra("avatar", avatars[avatarIndex])
            startActivity(intent)
        }
    }
}
