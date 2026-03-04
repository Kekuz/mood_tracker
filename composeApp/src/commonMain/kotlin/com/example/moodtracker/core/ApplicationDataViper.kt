package com.example.moodtracker.core

import androidx.room.TransactionScope
import androidx.room.execSQL
import androidx.room.immediateTransaction
import androidx.room.useWriterConnection
import co.touchlab.kermit.Logger
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

class ApplicationDataViper(
    private val dataBase: AppDatabase,
) {
    private val excludeTables = setOf("android_metadata", "room_master_table", "sqlite_sequence")

    suspend fun wipeApplicationData() {
        withContext(Dispatchers.IO) {
            dataBase.useWriterConnection { transactor ->
                transactor.immediateTransaction {
                    try {
                        val tableNames = getAllTableNames()

                        tableNames.forEach { tableName ->
                            execSQL("DELETE FROM `$tableName`")
                        }

                        execSQL("DELETE FROM `sqlite_sequence`")
                    } catch (e: Exception) {
                        Logger.e(e) { "Db reading error" }
                    }
                }
            }
        }
    }

    private suspend fun TransactionScope<Unit>.getAllTableNames(): List<String> {
        val tableNames = mutableListOf<String>()

        usePrepared("SELECT name FROM sqlite_master WHERE type='table'") { statement ->
            while (statement.step()) {
                val tableName = statement.getText(0)
                if (!excludeTables.contains(tableName) && !tableName.startsWith("sqlite_")) {
                    tableNames.add(tableName)
                }
            }
        }

        return tableNames
    }
}