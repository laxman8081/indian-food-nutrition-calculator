package com.example.data.repository

import android.content.Context
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppLanguage
import com.example.data.model.DailyGoals
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.poshanDataStore by preferencesDataStore(name = "poshan_prefs")

class PreferencesRepository(private val context: Context) {
    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val CALORIE_TARGET = doublePreferencesKey("calorie_target")
        val PROTEIN_TARGET = doublePreferencesKey("protein_target")
        val CARBS_TARGET = doublePreferencesKey("carbs_target")
        val FAT_TARGET = doublePreferencesKey("fat_target")
        val FIBER_TARGET = doublePreferencesKey("fiber_target")
    }

    val languageFlow: Flow<AppLanguage> = context.poshanDataStore.data.map { prefs ->
        val raw = prefs[Keys.LANGUAGE]
        AppLanguage.entries.firstOrNull { it.name == raw } ?: AppLanguage.ENGLISH
    }

    val dailyGoalsFlow: Flow<DailyGoals> = context.poshanDataStore.data.map { prefs ->
        DailyGoals(
            caloriesTarget = prefs[Keys.CALORIE_TARGET] ?: 2000.0,
            proteinTargetG = prefs[Keys.PROTEIN_TARGET] ?: 60.0,
            carbsTargetG = prefs[Keys.CARBS_TARGET] ?: 260.0,
            fatTargetG = prefs[Keys.FAT_TARGET] ?: 65.0,
            fiberTargetG = prefs[Keys.FIBER_TARGET] ?: 30.0
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.poshanDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.name
        }
    }

    suspend fun updateGoals(calories: Double, proteinG: Double, carbsG: Double, fatG: Double, fiberG: Double) {
        context.poshanDataStore.edit { prefs ->
            prefs[Keys.CALORIE_TARGET] = calories.coerceIn(800.0, 6000.0)
            prefs[Keys.PROTEIN_TARGET] = proteinG.coerceIn(20.0, 300.0)
            prefs[Keys.CARBS_TARGET] = carbsG.coerceIn(50.0, 600.0)
            prefs[Keys.FAT_TARGET] = fatG.coerceIn(15.0, 250.0)
            prefs[Keys.FIBER_TARGET] = fiberG.coerceIn(10.0, 100.0)
        }
    }
}
