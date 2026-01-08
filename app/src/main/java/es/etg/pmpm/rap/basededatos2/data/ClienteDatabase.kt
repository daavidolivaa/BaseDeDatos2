package es.etg.pmpm.rap.basededatos2.data

import androidx.room.Database
import androidx.room.RoomDatabase
import es.etg.pmpm.rap.basededatos2.data.dao.ClienteDao
import es.etg.pmpm.rap.basededatos2.data.dao.TelefonoDao
import es.etg.pmpm.rap.basededatos2.data.entity.ClienteEntity
import es.etg.pmpm.rap.basededatos2.data.entity.TelefonoEntity

@Database(entities = [ClienteEntity::class, TelefonoEntity::class], version = 1)
abstract class ClienteDatabase: RoomDatabase() {

    abstract fun clienteDao(): ClienteDao

    abstract fun telefonoDao(): TelefonoDao
}