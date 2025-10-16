package com.example.calculodeaposentadoria

import android.graphics.Color
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spnSexo = findViewById<Spinner>(R.id.spn_sexo)
        val txtIdade = findViewById<EditText>(R.id.txt_Idade)
        val txtContribuicao = findViewById<EditText>(R.id.txt_Contribuição)
        val btnCalcular = findViewById<Button>(R.id.btn_Calcular)
        val txtResultado = findViewById<TextView>(R.id.txt_Resultado)

        val sexoOptions = listOf("Selecione o sexo", "Masculino", "Feminino")

        val adapter = object : ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, sexoOptions) {
            override fun isEnabled(position: Int): Boolean {
                return position != 0
            }

            override fun getDropDownView(position: Int, convertView: android.view.View?, parent: android.view.ViewGroup): android.view.View {
                val view = super.getDropDownView(position, convertView, parent)
                val tv = view as TextView
                if (position == 0) {
                    tv.setTextColor(Color.GRAY)
                } else {
                    tv.setTextColor(Color.BLACK)
                }
                return view
            }
        }

        spnSexo.adapter = adapter
        spnSexo.setSelection(0)

        btnCalcular.setOnClickListener {
            if (spnSexo.selectedItemPosition == 0) {
                Toast.makeText(this, "Selecione o sexo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val idadeStr = txtIdade.text.toString()
            val contribuicaoStr = txtContribuicao.text.toString()

            if (idadeStr.isBlank()) {
                Toast.makeText(this, "Digite sua idade", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (contribuicaoStr.isBlank()) {
                Toast.makeText(this, "Digite o tempo de contribuição", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val idade = idadeStr.toInt()
            val contribuicao = contribuicaoStr.toInt()

            if (idade > 100) {
                Toast.makeText(this, "Idade inválida", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sexo = spnSexo.selectedItem as String

            val resultado: Int
            val resultContribuicao: Int
            if (sexo == "Masculino") {
                resultado = 65 - idade
                resultContribuicao = 35 - contribuicao
            } else {
                resultado = 60 - idade
                resultContribuicao = 30 - contribuicao
            }

            if (resultado <= 0 && resultContribuicao <= 0) {
                txtResultado.text = "Parabéns, você já pode se aposentar!"

                txtIdade.text.clear()
                txtContribuicao.text.clear()
                spnSexo.setSelection(0)
            } else {
                txtResultado.text = "Faltam $resultado anos e $resultContribuicao anos de contribuição para sua aposentadoria."
            }
        }
    }
}
