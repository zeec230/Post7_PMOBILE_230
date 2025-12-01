package com.vina.post77

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.vina.post77.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getIntExtra("pages", 0)
        val cover = intent.getStringExtra("cover")

        binding.txtTitle.text = title
        binding.txtRelease.text = releaseDate
        binding.txtDescription.text = description
        binding.txtPages.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .into(binding.imgDetail)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
