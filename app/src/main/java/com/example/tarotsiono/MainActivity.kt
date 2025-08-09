package com.example.tarotsiono

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

data class Carta(val nombre: String, val significado: String, val respuesta: String, val imagen: Int)

class MainActivity : AppCompatActivity() {

    private lateinit var cartaImage: ImageView
    private lateinit var nombreText: TextView
    private lateinit var significadoText: TextView
    private lateinit var respuestaText: TextView
    private lateinit var botonTirar: Button

    private lateinit var cartas: List<Carta>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        cartaImage = findViewById(R.id.imageViewCarta)
        nombreText = findViewById(R.id.textNombre)
        significadoText = findViewById(R.id.textSignificado)
        respuestaText = findViewById(R.id.textRespuesta)
        botonTirar = findViewById(R.id.botonTirar)

        cartas = listOf(
            Carta("El Loco", "Impulsividad, nuevas experiencias, libertad.", "Tal vez", R.drawable.el_loco),
            Carta("El Mago", "Iniciativa, acción, habilidad personal.", "Sí", R.drawable.el_mago),
            Carta("La Papisa", "Sabiduría, introspección, misterio.", "Replantea", R.drawable.la_papisa),
            Carta("La Emperatriz", "Fertilidad, creatividad, abundancia.", "Sí", R.drawable.la_emperatriz),
            Carta("El Emperador", "Estabilidad, estructura, control.", "Sí", R.drawable.el_emperador),
            Carta("El Papa", "Consejo, guía espiritual, tradición.", "Tal vez", R.drawable.el_papa),
            Carta("Los Enamorados", "Amor, decisiones importantes, deseo.", "Sí", R.drawable.los_enamorados),
            Carta("El Carro", "Victoria, avance, control de emociones.", "Sí", R.drawable.el_carro),
            Carta("La Justicia", "Equilibrio, verdad, ley.", "Replantea", R.drawable.la_justicia),
            Carta("El Ermitaño", "Soledad, búsqueda interior, sabiduría.", "Tal vez", R.drawable.el_ermitano),
            Carta("La Rueda de la Fortuna", "Cambio, destino, ciclos nuevos.", "Sí", R.drawable.la_rueda),
            Carta("La Fuerza", "Coraje, dominio, perseverancia.", "Sí", R.drawable.la_fuerza),
            Carta("El Colgado", "Pausa, sacrificio, nueva perspectiva.", "Replantea", R.drawable.el_colgado),
            Carta("La Muerte", "Transformación, fin necesario, renacimiento.", "No", R.drawable.la_muerte),
            Carta("La Templanza", "Armonía, equilibrio emocional, paciencia.", "Sí", R.drawable.la_templanza),
            Carta("El Diablo", "Dependencias, tentaciones, obsesión.", "No", R.drawable.el_diablo),
            Carta("La Torre", "Ruptura, revelación, caos repentino.", "No", R.drawable.la_torre),
            Carta("La Estrella", "Esperanza, fe, inspiración.", "Sí", R.drawable.la_estrella),
            Carta("La Luna", "Ilusiones, confusión, intuición.", "Tal vez", R.drawable.la_luna),
            Carta("El Sol", "Éxito, claridad, felicidad.", "Sí", R.drawable.el_sol),
            Carta("El Juicio", "Despertar, renovación, redención.", "Sí", R.drawable.el_juicio),
            Carta("El Mundo", "Logro, realización, plenitud.", "Sí", R.drawable.el_mundo)
        )

        botonTirar.setOnClickListener {
            val carta = cartas.random()
            cartaImage.setImageResource(carta.imagen)
            nombreText.text = carta.nombre
            significadoText.text = carta.significado
            respuestaText.text = "Respuesta: ${carta.respuesta}"
        }
    }
}
