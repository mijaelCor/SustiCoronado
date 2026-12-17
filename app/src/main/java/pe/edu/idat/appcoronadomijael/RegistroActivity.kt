package pe.edu.idat.appcoronadomijael

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import pe.edu.idat.appcoronadomijael.databinding.ActivityRegistroBinding
import pe.edu.idat.appcoronadomijael.db.MascotaRoomDatabase
import pe.edu.idat.appcoronadomijael.db.entity.Mascota

class RegistroActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityRegistroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnguardar.setOnClickListener(this)
        binding.btningresar.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btnguardar -> registrarMascota()
            R.id.btningresar -> {
                startActivity(Intent(this, HomeActivity::class.java))
            }
        }
    }

    private fun registrarMascota() {
        val codigo = binding.etcodigo.text.toString().trim()
        val nombre = binding.etnombre.text.toString().trim()
        val tipo = binding.ettipo.text.toString().trim()
        val edadTexto = binding.etedad.text.toString().trim()

        if (codigo.isEmpty() || nombre.isEmpty() || tipo.isEmpty() || edadTexto.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val edad = edadTexto.toIntOrNull()
        if (edad == null || edad <= 0) {
            Toast.makeText(this, "La edad debe ser mayor a 0", Toast.LENGTH_SHORT).show()
            return
        }

        val db = MascotaRoomDatabase.getDatabase(this)

        Thread {
            val existe = db.mascotaDao().existeCodigo(codigo)
            if (existe > 0) {
                runOnUiThread {
                    Toast.makeText(this, "El código ya existe", Toast.LENGTH_SHORT).show()
                }
            } else {
                val mascota = Mascota(codigo, nombre, tipo, edad)
                db.mascotaDao().insertar(mascota)
                runOnUiThread {
                    Toast.makeText(this, "Mascota registrada", Toast.LENGTH_SHORT).show()
                    limpiarCampos()
                }
            }
        }.start()
    }

    private fun limpiarCampos() {
        binding.etcodigo.setText("")
        binding.etnombre.setText("")
        binding.ettipo.setText("")
        binding.etedad.setText("")
        binding.etcodigo.requestFocus()
    }
}
