package com.example.gmail_clone

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(private val emails: List<Email>) :
        RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

  class EmailViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val sender: TextView = view.findViewById(R.id.sender)
    val subject: TextView = view.findViewById(R.id.subject)
    val snippet: TextView = view.findViewById(R.id.snippet)
    val time: TextView = view.findViewById(R.id.time)
    val avatarText: TextView = view.findViewById(R.id.avatar_text)
    val avatarBg: View = view.findViewById(R.id.avatar_bg)
    val star: ImageView = view.findViewById(R.id.star)
  }

  override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
    val view = LayoutInflater.from(parent.context).inflate(R.layout.item_email, parent, false)
    return EmailViewHolder(view)
  }

  override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
    val email = emails[position]
    holder.sender.text = email.sender
    holder.subject.text = email.subject
    holder.snippet.text = email.snippet
    holder.time.text = email.time
    holder.avatarText.text = email.initial

    // Set avatar background color
    val background = holder.avatarBg.background as GradientDrawable
    background.setColor(email.color)

    if (email.isUnread) {
      holder.sender.setTypeface(null, android.graphics.Typeface.BOLD)
      holder.subject.setTypeface(null, android.graphics.Typeface.BOLD)
      holder.time.setTypeface(null, android.graphics.Typeface.BOLD)
    } else {
      holder.sender.setTypeface(null, android.graphics.Typeface.NORMAL)
      holder.subject.setTypeface(null, android.graphics.Typeface.NORMAL)
      holder.time.setTypeface(null, android.graphics.Typeface.NORMAL)
    }
  }

  override fun getItemCount() = emails.size
}
