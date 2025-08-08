package com.example.raflylumuttest.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class TodoModel(
    val id: Int = 0,
    val title: String? = null,
    val userId: Int = 0,
    val isCompleted: Boolean = false,
): Parcelable
