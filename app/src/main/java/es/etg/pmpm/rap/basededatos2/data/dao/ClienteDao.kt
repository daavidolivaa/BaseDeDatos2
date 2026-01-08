package es.etg.pmpm.rap.basededatos2.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import es.etg.pmpm.rap.basededatos2.data.entity.ClienteEntity
import es.etg.pmpm.rap.basededatos2.data.entity.ClienteTelefonosEntity

@Dao
interface ClienteDao {

    @Transaction
    @Query("SELECT * FROM cliente")
    suspend fun getClientesTelefonos(): List<ClienteTelefonosEntity>

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cliente: ClienteEntity):Long

}