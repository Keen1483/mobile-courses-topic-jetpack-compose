package com.dongmo.coursetopic.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic(
    @DrawableRes
    val imageResourceId: Int,

    @StringRes
    val nameResourceId: Int,

    @StringRes
    val associatedCoursesNumber: Int
)