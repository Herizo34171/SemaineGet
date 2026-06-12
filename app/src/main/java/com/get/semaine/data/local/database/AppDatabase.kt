package com.get.semaine.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.get.semaine.data.local.dao.EventDao
import com.get.semaine.data.local.entity.EventEntity
import com.get.semaine.data.local.entity.ParticipantEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [EventEntity::class, ParticipantEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun eventDao(): EventDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "get_semaine_db"
                )
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Pré-remplissage des données initiales
                        INSTANCE?.let { database ->
                            CoroutineScope(Dispatchers.IO).launch {
                                prepopulate(database.eventDao())
                            }
                        }
                    }
                })
                .build().also { INSTANCE = it }
            }
        }

        private suspend fun prepopulate(dao: EventDao) {
            val events = listOf(
                EventEntity(title = "Cérémonie d'Ouverture GET", day = "Lundi",
                    startTime = "08:00", endTime = "10:00", location = "Amphithéâtre IAC",
                    description = "Lancement officiel de la semaine thématique GET."),
                EventEntity(title = "Atelier Kotlin Avancé", day = "Lundi",
                    startTime = "10:30", endTime = "12:30", location = "Salle A1",
                    description = "Deep dive dans les Coroutines et Flow."),
                EventEntity(title = "Conférence IA & Mobile", day = "Mardi",
                    startTime = "09:00", endTime = "11:00", location = "IAC",
                    description = "L'intelligence artificielle au service du mobile."),
                EventEntity(title = "Hackathon GET", day = "Mercredi",
                    startTime = "08:00", endTime = "18:00", location = "Labs GET",
                    description = "Compétition de développement en équipe."),
                EventEntity(title = "Table Ronde Startups", day = "Jeudi",
                    startTime = "14:00", endTime = "16:00", location = "Salle B2",
                    description = "Pitch et échanges avec des entrepreneurs locaux."),
                EventEntity(title = "Cérémonie de Clôture", day = "Vendredi",
                    startTime = "15:00", endTime = "17:00", location = "Amphithéâtre IAC",
                    description = "Remise des prix et bilan de la semaine.")
            )
            events.forEach { event ->
                val id = dao.insertEvent(event).toInt()
                dao.insertParticipants(listOf(
                    ParticipantEntity(eventId = id, fullName = "Dr. Rakoto Jean",
                        phone = "+261 34 00 000 01", email = "rakoto@iac.mg",
                        profession = "Directeur Pédagogique"),
                    ParticipantEntity(eventId = id, fullName = "Mme. Rasoa Claire",
                        phone = "+261 33 00 000 02", email = "rasoa@get.mg",
                        profession = "Ingénieure Logiciel")
                ))
            }
        }
    }
}