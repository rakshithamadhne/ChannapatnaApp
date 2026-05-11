package com.channapatna.nammapride.activities

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.channapatna.nammapride.R
import com.channapatna.nammapride.adapters.ToyAdapter
import com.channapatna.nammapride.models.Toy

class ToyCatalogActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_toy_catalog)

        val btnBack =
            findViewById<ImageView>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }

        val recyclerToys =
            findViewById<RecyclerView>(R.id.recyclerToys)

        recyclerToys.layoutManager =
            GridLayoutManager(this, 2)

        val isKannada =
            resources.configuration.locale.language == "kn"

        val toyList = if (isKannada) {

            arrayListOf(

                Toy(
                    toyId = "101001",
                    name = "ಕ್ಲಾಸಿಕ್ ಕುದುರೆ ಆಟಿಕೆ",
                    category = "GI ಟ್ಯಾಗ್ ಆಟಿಕೆ",
                    description = "ಸಾಂಪ್ರದಾಯಿಕ ಕೈತಯಾರಿಸಿದ ಕುದುರೆ ಆಟಿಕೆ.",
                    artisanName = "ರಾಜು ಗೌಡ",
                    price = "850"
                ),

                Toy(
                    toyId = "101002",
                    name = "ಮರದ ಆನೆ",
                    category = "GI ಟ್ಯಾಗ್ ಆಟಿಕೆ",
                    description = "ಪರಿಸರ ಸ್ನೇಹಿ ಆನೆ ಆಟಿಕೆ.",
                    artisanName = "ಲಕ್ಷ್ಮೀ ದೇವಿ",
                    price = "320"
                ),

                Toy(
                    toyId = "101003",
                    name = "ಸ್ಪಿನ್ನಿಂಗ್ ಟಾಪ್",
                    category = "GI ಟ್ಯಾಗ್ ಆಟಿಕೆ",
                    description = "ಬಣ್ಣಬಣ್ಣದ ತಿರುಗುವ ಆಟಿಕೆ.",
                    artisanName = "ಕೃಷ್ಣಮೂರ್ತಿ",
                    price = "180"
                ),

                Toy(
                    toyId = "101004",
                    name = "ಮಗು ರಾಟಲ್ ಸೆಟ್",
                    category = "GI ಟ್ಯಾಗ್ ಆಟಿಕೆ",
                    description = "ಮಕ್ಕಳಿಗೆ ಸುರಕ್ಷಿತ ಮರದ ರಾಟಲ್.",
                    artisanName = "ಸುಮಾ ಪಾಟೀಲ್",
                    price = "450"
                ),

                Toy(
                    toyId = "101005",
                    name = "ಮರದ ಅಡಿಗೆ ಸೆಟ್",
                    category = "GI ಟ್ಯಾಗ್ ಆಟಿಕೆ",
                    description = "ಮಕ್ಕಳ ಅಡಿಗೆ ಆಟಿಕೆ ಸೆಟ್.",
                    artisanName = "ವೆಂಕಟೇಶ್ ನಾಯ್ಡು",
                    price = "760"
                ),

                Toy(
                    toyId = "101006",
                    name = "ಗೂಡು ಗೊಂಬೆಗಳ ಸೆಟ್",
                    category = "GI ಟ್ಯಾಗ್ ಆಟಿಕೆ",
                    description = "ಸಾಂಪ್ರದಾಯಿಕ ಗೊಂಬೆಗಳ ಸೆಟ್.",
                    artisanName = "ರಾಜು ಗೌಡ",
                    price = "640"
                )
            )

        } else {

            arrayListOf(

                Toy(
                    toyId = "101001",
                    name = "Classic Rocking Horse",
                    category = "GI Tagged Toy",
                    description = "Traditional handmade rocking horse.",
                    artisanName = "Raju Gowda",
                    price = "850"
                ),

                Toy(
                    toyId = "101002",
                    name = "Wooden Elephant",
                    category = "GI Tagged Toy",
                    description = "Eco friendly elephant toy.",
                    artisanName = "Lakshmi Devi",
                    price = "320"
                ),

                Toy(
                    toyId = "101003",
                    name = "Traditional Spinning Top",
                    category = "GI Tagged Toy",
                    description = "Colorful spinning top.",
                    artisanName = "Krishnamurthy",
                    price = "180"
                ),

                Toy(
                    toyId = "101004",
                    name = "Baby Rattle Set",
                    category = "GI Tagged Toy",
                    description = "Safe wooden rattles.",
                    artisanName = "Suma Patil",
                    price = "450"
                ),

                Toy(
                    toyId = "101005",
                    name = "Wooden Kitchen Set",
                    category = "GI Tagged Toy",
                    description = "Kids kitchen toy set.",
                    artisanName = "Venkatesh Naidu",
                    price = "760"
                ),

                Toy(
                    toyId = "101006",
                    name = "Nesting Dolls Set",
                    category = "GI Tagged Toy",
                    description = "Traditional nesting dolls.",
                    artisanName = "Raju Gowda",
                    price = "640"
                )
            )
        }

        recyclerToys.adapter =
            ToyAdapter(toyList)
    }
}