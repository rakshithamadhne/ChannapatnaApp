package com.channapatna.nammapride.utils

import com.channapatna.nammapride.models.Artisan
import com.channapatna.nammapride.models.Toy
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase

object FirebaseHelper {

    private val database = Firebase.database
    val toysRef = database.getReference("toys")
    val artisansRef = database.getReference("artisans")

    fun seedDemoData() {
        // Seed Artisans
        val artisans = listOf(
            Artisan(
                artisanId = "A001",
                name = "Raju Gowda",
                workshopName = "Gowda Crafts",
                location = "Channapatna Main Bazaar",
                experience = "25 Years",
                speciality = "Rocking Horses & Dolls",
                phone = "+91 9876543210",
                story = "Raju Gowda started his craft journey at age 12, learning from his father. He uses only traditional Hale wood sourced from sustainable forests and natural lac dyes in vibrant hues. His toys are known across Karnataka.",
                rating = 4.8f
            ),
            Artisan(
                artisanId = "A002",
                name = "Lakshmi Devi",
                workshopName = "Devi Toy House",
                location = "Channapatna 2nd Cross",
                experience = "18 Years",
                speciality = "Animal Figurines & Puzzles",
                phone = "+91 9876543211",
                story = "Lakshmi Devi is one of the few women artisans of Channapatna who runs her own workshop. She specializes in intricate animal figurines painted with non-toxic natural dyes safe for children.",
                rating = 4.7f
            ),
            Artisan(
                artisanId = "A003",
                name = "Krishnamurthy S",
                workshopName = "Heritage Craft Studio",
                location = "Channapatna Gandhi Nagar",
                experience = "32 Years",
                speciality = "Spinning Tops & Traditional Sets",
                phone = "+91 9876543212",
                story = "With over three decades of experience, Krishnamurthy is a master craftsman who has won multiple state awards. His spinning tops are famous for their perfect balance and vivid colours.",
                rating = 4.9f
            ),
            Artisan(
                artisanId = "A004",
                name = "Suma Patil",
                workshopName = "Patil Art Center",
                location = "Channapatna Market Road",
                experience = "14 Years",
                speciality = "Baby Rattles & Musical Toys",
                phone = "+91 9876543213",
                story = "Suma Patil combines modern design sensibilities with traditional craftsmanship. Her baby rattles made from Hale wood have gained popularity among eco-conscious parents across India.",
                rating = 4.6f
            ),
            Artisan(
                artisanId = "A005",
                name = "Venkatesh Naidu",
                workshopName = "Naidu Classic Toys",
                location = "Channapatna Industrial Area",
                experience = "22 Years",
                speciality = "Decorative Pieces & Kitchenware",
                phone = "+91 9876543214",
                story = "Venkatesh Naidu runs a family workshop that has been in business for three generations. He exports his handcrafted toys and wooden kitchenware sets to Europe and the USA.",
                rating = 4.7f
            )
        )

        artisans.forEach { artisan ->
            artisansRef.child(artisan.artisanId).setValue(artisan)
        }

        // Seed Toys
        val toys = listOf(
            Toy(toyId = "101001", name = "Classic Rocking Horse", category = "Rocking Toys",
                description = "A beautifully crafted rocking horse made from premium Hale wood, painted with natural lac dyes in vibrant colors. Safe for children above 2 years.",
                artisanId = "A001", artisanName = "Raju Gowda", isAuthentic = true,
                price = "₹850", material = "Hale Wood", dyeType = "Natural Lac Dye"),
            Toy(toyId = "102002", name = "Wooden Elephant", category = "Animal Figurines",
                description = "Hand-carved wooden elephant with intricate detailing, representing the royal elephant of Karnataka. A perfect decorative piece and children's toy.",
                artisanId = "A002", artisanName = "Lakshmi Devi", isAuthentic = true,
                price = "₹320", material = "Hale Wood", dyeType = "Natural Lac Dye"),
            Toy(toyId = "103003", name = "Traditional Spinning Top", category = "Spinning Toys",
                description = "The iconic Channapatna spinning top, perfectly balanced for long spins. Painted with traditional geometric patterns using natural dyes.",
                artisanId = "A003", artisanName = "Krishnamurthy S", isAuthentic = true,
                price = "₹180", material = "Hale Wood", dyeType = "Natural Lac Dye"),
            Toy(toyId = "104004", name = "Baby Rattle Set", category = "Baby Toys",
                description = "A set of 3 colorful baby rattles made from non-toxic Hale wood and natural lac dyes. Perfect for infants and safe for chewing.",
                artisanId = "A004", artisanName = "Suma Patil", isAuthentic = true,
                price = "₹450", material = "Hale Wood", dyeType = "Natural Lac Dye"),
            Toy(toyId = "105005", name = "Wooden Kitchen Set", category = "Play Sets",
                description = "A complete kitchen play set with pots, pans, and utensils all carved from Hale wood. Encourages imaginative play in children.",
                artisanId = "A005", artisanName = "Venkatesh Naidu", isAuthentic = true,
                price = "₹1200", material = "Hale Wood", dyeType = "Natural Lac Dye"),
            Toy(toyId = "106006", name = "Nesting Dolls Set", category = "Dolls",
                description = "A set of 5 beautifully painted nesting dolls, each fitting inside the other. Each doll tells a story from Karnataka's folklore.",
                artisanId = "A001", artisanName = "Raju Gowda", isAuthentic = true,
                price = "₹680", material = "Hale Wood", dyeType = "Natural Lac Dye"),
            Toy(toyId = "107007", name = "Wooden Puzzle Board", category = "Puzzles",
                description = "An educational wooden puzzle board featuring the map of India with states. Made from Hale wood with natural dyes for a safe learning experience.",
                artisanId = "A002", artisanName = "Lakshmi Devi", isAuthentic = true,
                price = "₹550", material = "Hale Wood", dyeType = "Natural Lac Dye"),
            Toy(toyId = "108008", name = "Peacock Figurine", category = "Decorative",
                description = "An exquisite peacock figurine with hand-painted feathers. A symbol of India's national bird crafted with traditional techniques.",
                artisanId = "A003", artisanName = "Krishnamurthy S", isAuthentic = true,
                price = "₹920", material = "Hale Wood", dyeType = "Natural Lac Dye")
        )

        toys.forEach { toy ->
            toysRef.child(toy.toyId).setValue(toy)
        }
    }
}
