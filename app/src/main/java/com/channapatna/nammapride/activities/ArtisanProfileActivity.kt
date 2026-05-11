package com.channapatna.nammapride.activities

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.channapatna.nammapride.databinding.ActivityArtisanProfileBinding
import com.channapatna.nammapride.models.Artisan
import com.channapatna.nammapride.utils.FirebaseHelper
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener

class ArtisanProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityArtisanProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityArtisanProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Artisan Profile"

        val artisanId = intent.getStringExtra("ARTISAN_ID") ?: return
        loadArtisan(artisanId)
    }

    private fun loadArtisan(artisanId: String) {
        FirebaseHelper.artisansRef.child(artisanId)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val artisan = snapshot.getValue(Artisan::class.java)
                    artisan?.let { displayArtisan(it) }
                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@ArtisanProfileActivity, "Error loading artisan", Toast.LENGTH_SHORT).show()
                }
            })
    }

    private fun displayArtisan(artisan: Artisan) {
        binding.tvArtisanName.text = artisan.name
        binding.tvWorkshop.text = artisan.workshopName
        binding.tvLocation.text = "📍 ${artisan.location}"
        binding.tvExperience.text = "⏱ ${artisan.experience} of Experience"
        binding.tvSpeciality.text = "🎨 ${artisan.speciality}"
        binding.tvPhone.text = "📞 ${artisan.phone}"
        binding.tvStory.text = artisan.story
        binding.tvRating.text = "⭐ ${artisan.rating}/5.0"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
