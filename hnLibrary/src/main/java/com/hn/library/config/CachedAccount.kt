package com.hn.library.config

import androidx.annotation.Keep

@Keep
data class CachedAccount(
    val id: String,
    var token: String,
    val nickname: String?,
    val phone: String?,
    val avatar: String?,
)