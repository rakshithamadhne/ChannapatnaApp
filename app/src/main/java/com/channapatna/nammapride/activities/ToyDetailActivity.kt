package com.channapatna.nammapride.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.channapatna.nammapride.R

class ToyDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_toy_detail)

        // BACK BUTTON

        val btnBack =
            findViewById<ImageView>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }

        // VIEWS

        val tvToolbarTitle =
            findViewById<TextView>(R.id.tvToolbarTitle)

        val tvEmoji =
            findViewById<TextView>(R.id.tvEmoji)

        val tvToyName =
            findViewById<TextView>(R.id.tvToyName)

        val tvCategory =
            findViewById<TextView>(R.id.tvCategory)

        val tvPrice =
            findViewById<TextView>(R.id.tvPrice)

        val tvArtisan =
            findViewById<TextView>(R.id.tvArtisan)

        val tvMaterial =
            findViewById<TextView>(R.id.tvMaterial)

        val tvDye =
            findViewById<TextView>(R.id.tvDye)

        val tvToyId =
            findViewById<TextView>(R.id.tvToyId)

        val btnViewArtisan =
            findViewById<Button>(R.id.btnViewArtisan)

        // GET DATA

        val toyName =
            intent.getStringExtra("toy_name")
                ?: "Toy"

        val category =
            intent.getStringExtra("toy_category")
                ?: "GI Tagged Toy"

        val price =
            intent.getStringExtra("toy_price")
                ?: "0"

        val isKannada =
            resources.configuration.locale.language == "kn"

        val artisan = when (toyName) {

            "Classic Rocking Horse",
            "ಕ್ಲಾಸಿಕ್ ಕುದುರೆ ಆಟಿಕೆ" ->

                if (isKannada)
                    "ರಾಜು ಗೌಡ"
                else
                    "Raju Gowda"

            "Wooden Elephant",
            "ಮರದ ಆನೆ" ->

                if (isKannada)
                    "ಲಕ್ಷ್ಮೀ ದೇವಿ"
                else
                    "Lakshmi Devi"

            "Traditional Spinning Top",
            "ಸ್ಪಿನ್ನಿಂಗ್ ಟಾಪ್" ->

                if (isKannada)
                    "ಕೃಷ್ಣಮೂರ್ತಿ"
                else
                    "Krishnamurthy"

            "Baby Rattle Set",
            "ಮಗು ರಾಟಲ್ ಸೆಟ್" ->

                if (isKannada)
                    "ಸುಮಾ ಪಾಟೀಲ್"
                else
                    "Suma Patil"

            "Wooden Kitchen Set",
            "ಮರದ ಅಡಿಗೆ ಸೆಟ್" ->

                if (isKannada)
                    "ವೆಂಕಟೇಶ್ ನಾಯ್ಡು"
                else
                    "Venkatesh Naidu"

            else ->

                if (isKannada)
                    "ರಾಜು ಗೌಡ"
                else
                    "Raju Gowda"
        }

        val material =
            intent.getStringExtra("toy_material")
                ?: "Hale Wood"

        val dye =
            intent.getStringExtra("toy_dye")
                ?: "Natural Lac Dye"

        val toyId =
            intent.getStringExtra("toy_id")
                ?: "0000"

        // SET DATA

        tvToolbarTitle.text = toyName

        tvToyName.text = toyName

        tvCategory.text = category

        tvPrice.text = price

        tvArtisan.text = "By $artisan"

        tvMaterial.text = material

        tvDye.text = dye

        tvToyId.text = toyId

        // DIFFERENT EMOJIS

        when (toyName) {

            "Classic Rocking Horse",
            "ಕ್ಲಾಸಿಕ್ ಕುದುರೆ ಆಟಿಕೆ" ->
                tvEmoji.text = "🐴"

            "Wooden Elephant",
            "ಮರದ ಆನೆ" ->
                tvEmoji.text = "🐘"

            "Traditional Spinning Top",
            "ಸ್ಪಿನ್ನಿಂಗ್ ಟಾಪ್" ->
                tvEmoji.text = "🌀"

            "Baby Rattle Set",
            "ಮಗು ರಾಟಲ್ ಸೆಟ್" ->
                tvEmoji.text = "🍼"

            "Wooden Kitchen Set",
            "ಮರದ ಅಡಿಗೆ ಸೆಟ್" ->
                tvEmoji.text = "🍳"

            else ->
                tvEmoji.text = "🪆"
        }

        // VIEW ARTISAN PROFILE

        btnViewArtisan.setOnClickListener {

            val intent =
                Intent(
                    this,
                    ArtisanDetailActivity::class.java
                )

            intent.putExtra(
                "artisan_name",
                artisan
            )

            when (artisan) {

                "Raju Gowda",
                "ರಾಜು ಗೌಡ" -> {

                    intent.putExtra(
                        "artisan_workshop",
                        "Gowda Crafts"
                    )

                    intent.putExtra(
                        "artisan_location",
                        "Channapatna Main Bazaar"
                    )

                    intent.putExtra(
                        "artisan_experience",
                        "25 Years"
                    )

                    intent.putExtra(
                        "artisan_speciality",
                        "Rocking Horses & Dolls"
                    )

                    intent.putExtra(
                        "artisan_rating",
                        4.8f
                    )
                }

                "Lakshmi Devi",
                "ಲಕ್ಷ್ಮೀ ದೇವಿ" -> {

                    intent.putExtra(
                        "artisan_workshop",
                        "Devi Toy House"
                    )

                    intent.putExtra(
                        "artisan_location",
                        "Channapatna 2nd Cross"
                    )

                    intent.putExtra(
                        "artisan_experience",
                        "18 Years"
                    )

                    intent.putExtra(
                        "artisan_speciality",
                        "Animal Figurines"
                    )

                    intent.putExtra(
                        "artisan_rating",
                        4.7f
                    )
                }

                "Krishnamurthy",
                "ಕೃಷ್ಣಮೂರ್ತಿ" -> {

                    intent.putExtra(
                        "artisan_workshop",
                        "Heritage Crafts"
                    )

                    intent.putExtra(
                        "artisan_location",
                        "Channapatna Circle"
                    )

                    intent.putExtra(
                        "artisan_experience",
                        "32 Years"
                    )

                    intent.putExtra(
                        "artisan_speciality",
                        "Traditional Toys"
                    )

                    intent.putExtra(
                        "artisan_rating",
                        4.9f
                    )
                }

                "Suma Patil",
                "ಸುಮಾ ಪಾಟೀಲ್" -> {

                    intent.putExtra(
                        "artisan_workshop",
                        "Patil Art Center"
                    )

                    intent.putExtra(
                        "artisan_location",
                        "Market Road"
                    )

                    intent.putExtra(
                        "artisan_experience",
                        "14 Years"
                    )

                    intent.putExtra(
                        "artisan_speciality",
                        "Kids Wooden Toys"
                    )

                    intent.putExtra(
                        "artisan_rating",
                        4.6f
                    )
                }

                else -> {

                    intent.putExtra(
                        "artisan_workshop",
                        "Naidu Toys"
                    )

                    intent.putExtra(
                        "artisan_location",
                        "Ramanagara Road"
                    )

                    intent.putExtra(
                        "artisan_experience",
                        "22 Years"
                    )

                    intent.putExtra(
                        "artisan_speciality",
                        "Kitchen Sets"
                    )

                    intent.putExtra(
                        "artisan_rating",
                        4.8f
                    )
                }
            }

            startActivity(intent)
        }
    }
}