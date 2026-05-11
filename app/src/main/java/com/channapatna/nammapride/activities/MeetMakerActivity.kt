package com.channapatna.nammapride.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.channapatna.nammapride.R
import com.channapatna.nammapride.adapters.ArtisanAdapter
import com.channapatna.nammapride.models.Artisan

class MeetMakerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_meet_maker)

        val recyclerArtisans =
            findViewById<RecyclerView>(R.id.recyclerArtisans)

        val tvCount =
            findViewById<TextView>(R.id.tvCount)

        val btnBack =
            findViewById<ImageView>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }

        val isKannada =
            resources.configuration.locale.language == "kn"

        val artisanList = arrayListOf(

            Artisan(
                artisanId = "1",
                name = if (isKannada) "ರಾಜು ಗೌಡ" else "Raju Gowda",
                workshopName = if (isKannada) "ಗೌಡ ಕ್ರಾಫ್ಟ್ಸ್" else "Gowda Crafts",
                location = if (isKannada) "ಚನ್ನಪಟ್ಟಣ ಮುಖ್ಯ ಬಜಾರ್" else "Channapatna Main Bazaar",
                experience = if (isKannada) "25 ವರ್ಷ" else "25 Years",
                speciality = if (isKannada) "ಕುದುರೆ ಹಾಗೂ ಗೊಂಬೆಗಳು" else "Rocking Horses & Dolls",
                rating = 4.8f
            ),

            Artisan(
                artisanId = "2",
                name = if (isKannada) "ಲಕ್ಷ್ಮೀ ದೇವಿ" else "Lakshmi Devi",
                workshopName = if (isKannada) "ದೇವಿ ಟಾಯ್ ಹೌಸ್" else "Devi Toy House",
                location = if (isKannada) "ಚನ್ನಪಟ್ಟಣ 2ನೇ ಕ್ರಾಸ್" else "Channapatna 2nd Cross",
                experience = if (isKannada) "18 ವರ್ಷ" else "18 Years",
                speciality = if (isKannada) "ಪ್ರಾಣಿಗಳ ಗೊಂಬೆಗಳು" else "Animal Figurines",
                rating = 4.7f
            ),

            Artisan(
                artisanId = "3",
                name = if (isKannada) "ಕೃಷ್ಣಮೂರ್ತಿ" else "Krishnamurthy",
                workshopName = if (isKannada) "ಹೆರಿಟೇಜ್ ಕ್ರಾಫ್ಟ್ಸ್" else "Heritage Crafts",
                location = if (isKannada) "ಚನ್ನಪಟ್ಟಣ ಸರ್ಕಲ್" else "Channapatna Circle",
                experience = if (isKannada) "32 ವರ್ಷ" else "32 Years",
                speciality = if (isKannada) "ಸಾಂಪ್ರದಾಯಿಕ ಆಟಿಕೆಗಳು" else "Traditional Toys",
                rating = 4.9f
            ),

            Artisan(
                artisanId = "4",
                name = if (isKannada) "ಸುಮಾ ಪಾಟೀಲ್" else "Suma Patil",
                workshopName = if (isKannada) "ಪಾಟೀಲ್ ಆರ್ಟ್ ಸೆಂಟರ್" else "Patil Art Center",
                location = if (isKannada) "ಮಾರ್ಕೆಟ್ ರಸ್ತೆ" else "Market Road",
                experience = if (isKannada) "14 ವರ್ಷ" else "14 Years",
                speciality = if (isKannada) "ಮಕ್ಕಳ ಮರದ ಆಟಿಕೆಗಳು" else "Kids Wooden Toys",
                rating = 4.6f
            ),

            Artisan(
                artisanId = "5",
                name = if (isKannada) "ವೆಂಕಟೇಶ್ ನಾಯ್ಡು" else "Venkatesh Naidu",
                workshopName = if (isKannada) "ನಾಯ್ಡು ಟಾಯ್ಸ್" else "Naidu Toys",
                location = if (isKannada) "ರಾಮನಗರ ರಸ್ತೆ" else "Ramanagara Road",
                experience = if (isKannada) "22 ವರ್ಷ" else "22 Years",
                speciality = if (isKannada) "ಅಡಿಗೆ ಆಟಿಕೆಗಳು" else "Kitchen Sets",
                rating = 4.8f
            )
        )

        tvCount.text =
            "${artisanList.size} Artisans Found"

        recyclerArtisans.layoutManager =
            LinearLayoutManager(this)

        recyclerArtisans.adapter =
            ArtisanAdapter(artisanList) { artisan ->

                val intent =
                    Intent(
                        this,
                        ArtisanDetailActivity::class.java
                    )

                intent.putExtra(
                    "artisan_id",
                    artisan.artisanId
                )

                intent.putExtra(
                    "artisan_name",
                    artisan.name
                )

                intent.putExtra(
                    "artisan_workshop",
                    artisan.workshopName
                )

                intent.putExtra(
                    "artisan_location",
                    artisan.location
                )

                intent.putExtra(
                    "artisan_experience",
                    artisan.experience
                )

                intent.putExtra(
                    "artisan_speciality",
                    artisan.speciality
                )

                intent.putExtra(
                    "artisan_rating",
                    artisan.rating
                )

                startActivity(intent)
            }
    }
}