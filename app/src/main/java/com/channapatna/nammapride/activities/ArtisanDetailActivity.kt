package com.channapatna.nammapride.activities

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.channapatna.nammapride.R

class ArtisanDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_artisan_detail)

        val btnBack =
            findViewById<ImageView?>(R.id.btnBack)

        btnBack?.setOnClickListener {
            finish()
        }

        val tvToolbarName =
            findViewById<TextView?>(R.id.tvToolbarName)

        val tvName =
            findViewById<TextView?>(R.id.tvName)

        val tvWorkshop =
            findViewById<TextView?>(R.id.tvWorkshop)

        val tvRating =
            findViewById<TextView?>(R.id.tvRating)

        val tvLocation =
            findViewById<TextView?>(R.id.tvLocation)

        val tvExperience =
            findViewById<TextView?>(R.id.tvExperience)

        val tvSpeciality =
            findViewById<TextView?>(R.id.tvSpeciality)

        val tvPhone =
            findViewById<TextView?>(R.id.tvPhone)

        val tvStory =
            findViewById<TextView?>(R.id.tvStory)

        val currentLanguage =
            resources.configuration.locale.language

        val isKannada =
            currentLanguage == "kn"

        val name =
            intent.getStringExtra("artisan_name")
                ?: "Unknown"

        val workshop =
            intent.getStringExtra("artisan_workshop")
                ?: "Workshop"

        val location =
            intent.getStringExtra("artisan_location")
                ?: "Channapatna"

        val experience =
            intent.getStringExtra("artisan_experience")
                ?: "10 Years"

        val speciality =
            intent.getStringExtra("artisan_speciality")
                ?: "Wooden Toys"

        val rating =
            intent.getFloatExtra(
                "artisan_rating",
                4.5f
            )

        // COMMON DETAILS

        tvRating?.text =
            "⭐ $rating/5.0"

        tvLocation?.text =
            "📍 $location"

        tvExperience?.text =
            "⏱ $experience"

        tvSpeciality?.text =
            "🎨 $speciality"

        tvPhone?.text =
            "📞 +91 9876543210"

        // LANGUAGE SUPPORT

        if (isKannada) {

            tvToolbarName?.text = name

            tvName?.text = name

            tvWorkshop?.text = workshop

            tvStory?.text =
                "$name ಚನ್ನಪಟ್ಟಣದ ಸಾಂಪ್ರದಾಯಿಕ ಕಲಾವಿದರಾಗಿದ್ದು ಪರಿಸರ ಸ್ನೇಹಿ ಮರದ ಆಟಿಕೆಗಳನ್ನು ತಯಾರಿಸುತ್ತಾರೆ."

        } else {

            tvToolbarName?.text = name

            tvName?.text = name

            tvWorkshop?.text = workshop

            tvStory?.text =
                "$name is a traditional Channapatna artisan known for handcrafted eco-friendly wooden toys made using natural colors and heritage techniques."
        }
    }
}