package es.etg.dam.login

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val nombre = intent.getStringExtra("nombre")
        val txtBienvenido = findViewById<TextView>(R.id.txtBienvenido)
        txtBienvenido.text = "Bienvenido, $nombre"

        findViewById<Button>(R.id.btnVolver).setOnClickListener {
            finish()
        }
    }
}
