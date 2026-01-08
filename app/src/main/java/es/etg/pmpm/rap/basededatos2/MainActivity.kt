package es.etg.pmpm.rap.basededatos2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import es.etg.pmpm.rap.basededatos2.data.ClienteDatabase
import es.etg.pmpm.rap.basededatos2.data.entity.ClienteEntity
import es.etg.pmpm.rap.basededatos2.data.entity.ClienteTelefonosEntity
import es.etg.pmpm.rap.basededatos2.data.entity.TelefonoEntity
import es.etg.pmpm.rap.basededatos2.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    companion object {
        lateinit var database: ClienteDatabase
        const val DATABASE_NAME = "cliente-db"
    }

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        MainActivity.database = Room.databaseBuilder(
            this,
            ClienteDatabase::class.java,
            DATABASE_NAME
        ).build()

        guardar()

    }

    private fun guardar() {
        val clienteDao = database.clienteDao()
        val telefonoDao = database.telefonoDao();

        var clienteId: Long = 0;
        val cliente = ClienteEntity(0, "Alumno", "Apellidos");
        var lista: List<ClienteTelefonosEntity>

        CoroutineScope(Dispatchers.IO).launch {

            clienteId = clienteDao.insert(cliente)

            val telefono = TelefonoEntity(0, "tel1", clienteId)
            telefonoDao.insert(telefono)

            lista = clienteDao.getClientesTelefonos();
        }

        Toast.makeText(this, "Todo cargado", Toast.LENGTH_LONG).show()

    }
}