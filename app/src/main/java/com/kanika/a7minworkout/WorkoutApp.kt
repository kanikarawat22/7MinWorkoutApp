package com.kanika.a7minworkout

import android.app.Application
import com.kanika.a7minworkout.ui.theme.HistoryDatabase

class WorkoutApp: Application() {
    val db: HistoryDatabase by lazy {
        HistoryDatabase.Companion.getInstance((this))
    }
}