package com.fic.myapplication

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {

    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var btnCalcular: Button
    private lateinit var tvResultado: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        inicializarVistas()
        configurarEvento()
    }

    private fun inicializarVistas(){
         etPeso = findViewById(R.id.etPeso)
         etAltura = findViewById(R.id.etAltura)
         btnCalcular = findViewById(R.id.btnCalcular)
         tvResultado = findViewById(R.id.tvResultado)
    }

    private fun configurarEvento(){
        btnCalcular.setOnClickListener {
            procesarCalculoIMC()
        }
    }

    private fun procesarCalculoIMC(){
        val pesoStr = etPeso.text.toString()
        val alturaStr = etAltura.text.toString()

        if (pesoStr.isNotEmpty() && alturaStr.isNotEmpty()){

            val imc = calcularIMC(pesoStr.toDouble(),alturaStr.toDouble())
            mostrarResultadoIMC(imc, tvResultado)
        }else{
            tvResultado.text = "Por favor, proporcione todos los datos"
            tvResultado.setTextColor(Color.RED)
        }
    }

    private fun calcularIMC(peso: Double, altura: Double): Double{
        return peso / (altura * altura)
    }

    fun mostrarResultadoIMC(imc:Double, etiqueta: TextView){
        val imcFormateado = String.format("%.2f",imc)

        val (mensaje, color) = when {
            imc < 18.5 -> "Peso bajo" to Color.BLUE
            imc < 25.0 -> "Peso normal" to Color.GREEN
            imc < 30.0 -> "Sobrepeso" to Color.MAGENTA
            else -> "Obesidad" to Color.RED
        }

        etiqueta.text = getString(R.string.imc_resultado, imcFormateado,mensaje)
        etiqueta.setTextColor(color)
    }

}