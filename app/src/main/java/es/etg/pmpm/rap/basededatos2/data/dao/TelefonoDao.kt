package es.etg.pmpm.rap.basededatos2.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import es.etg.pmpm.rap.basededatos2.data.entity.TelefonoEntity

@Dao
interface TelefonoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(telefono: TelefonoEntity)
}