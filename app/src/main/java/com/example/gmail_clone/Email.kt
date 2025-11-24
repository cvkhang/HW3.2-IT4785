package com.example.gmail_clone

data class Email(
    val sender: String,
    val subject: String,
    val snippet: String,
    val time: String,
    val color: Int,
    val initial: String,
    val isUnread: Boolean = false,
    val isStarred: Boolean = false
)
