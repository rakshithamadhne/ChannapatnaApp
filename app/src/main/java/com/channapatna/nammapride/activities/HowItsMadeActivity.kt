package com.channapatna.nammapride.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.channapatna.nammapride.databinding.ActivityHowItsMadeBinding

class HowItsMadeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHowItsMadeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHowItsMadeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "How It's Made"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
