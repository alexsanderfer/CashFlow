/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
class Category() {
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0
    var name: String = ""
    var colorInt: Int = Color.Black.toArgb()

    var color: Color
        get() = Color(colorInt)
        set(value) {
            colorInt = value.toArgb()
        }

    constructor(name: String, color: Color) : this() {
        this.name = name
        this.color = color
    }
}
