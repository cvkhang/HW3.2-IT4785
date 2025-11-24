package com.example.gmail_clone

import android.os.Bundle
import android.view.Menu
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)

    val toolbar = findViewById<Toolbar>(R.id.toolbar)
    setSupportActionBar(toolbar)

    val recyclerView = findViewById<RecyclerView>(R.id.recycler_view)
    recyclerView.layoutManager = LinearLayoutManager(this)

    val emails =
            listOf(
                    Email(
                            "Edurila.com",
                            "$19 Only (First 10 spots) - Bestselling...",
                            "Are you looking to Learn Web Designin...",
                            "12:34 PM",
                            ContextCompat.getColor(this, R.color.avatar_3),
                            "E"
                    ),
                    Email(
                            "Chris Abad",
                            "Help make Campaign Monitor better",
                            "Let us know your thoughts! No Images...",
                            "11:22 AM",
                            ContextCompat.getColor(this, R.color.avatar_1),
                            "C",
                            isUnread = true
                    ),
                    Email(
                            "Tuto.com",
                            "8h de formation gratuite et les nouvea...",
                            "Photoshop, SEO, Blender, CSS, WordPre...",
                            "11:04 AM",
                            ContextCompat.getColor(this, R.color.avatar_2),
                            "T"
                    ),
                    Email(
                            "support",
                            "Société Ovh : suivi de vos services - hp...",
                            "SAS OVH - http://www.ovh.com 2 rue K...",
                            "10:26 AM",
                            ContextCompat.getColor(this, R.color.text_secondary),
                            "S"
                    ),
                    Email(
                            "Matt from Ionic",
                            "The New Ionic Creator Is Here!",
                            "Announcing the all-new Creator, build...",
                            "10:15 AM",
                            ContextCompat.getColor(this, R.color.avatar_2),
                            "M"
                    )
            )

    val adapter = EmailAdapter(emails)
    recyclerView.adapter = adapter
  }

  override fun onCreateOptionsMenu(menu: Menu): Boolean {
    menuInflater.inflate(R.menu.menu_main, menu)
    return true
  }
}
