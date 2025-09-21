package br.edu.ifsp.scl.memotive

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.ifsp.scl.memotive.databinding.ActivityMainBinding
import kotlin.toString
private  var binding : ActivityMainBinding? = null
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Inflando
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        val btn_update = binding?.btnUpdate


        binding?.apply {
            btn_update?.setOnClickListener {
                var name = inputNameEt.text.toString().trim()
                msg_update(name)
            }
        }
    }
}

fun msg_update(name : String){
    val msg_list = listOf(
        "Continue trabalhando duro!",
        "Nunca desista!",
        "Mantenha a cabeça erguida!",
        "Dificuldade é crescimento!",
        "Hoje é o primeiro dia do resto da sua vida!"
    )
    val index = (0..4).random()
    val text =  if (name.isNotEmpty()) {
        " Olá, $name! \n ${msg_list[index]}"
    }
    else {
         "Por favor, digite seu nome!"
    }
    binding?.textTv?.text = text
}

