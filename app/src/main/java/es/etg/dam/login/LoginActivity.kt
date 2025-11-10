package es.etg.dam.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val nombre = leer()
        if (!nombre.isNullOrEmpty()) {
            findViewById<EditText>(R.id.txtUsuario).setText(nombre)
        }

        findViewById<View>(R.id.btnGuardar).setOnClickListener {
            guardar(it)
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("nombre", findViewById<EditText>(R.id.txtUsuario).text.toString())
            startActivity(intent)
        }
    }

    fun guardar(view: View) {
        val nombre = findViewById<EditText>(R.id.txtUsuario).text
        val sharedPref = getPreferences(MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putString("nombre", nombre.toString())
        editor.apply()
    }

    fun leer(): String? {
        val sharedPref = getPreferences(MODE_PRIVATE)
        return sharedPref.getString("nombre", "")
    }
}

