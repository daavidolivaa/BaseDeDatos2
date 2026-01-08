package es.etg.pmpm.rap.basededatos2.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cliente")
data class ClienteEntity(

    @PrimaryKey(autoGenerate = true)
    val id:Long = 0,
    val nombre:String = "",
    val apellidos:String = ""
)