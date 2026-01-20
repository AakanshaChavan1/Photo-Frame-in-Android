package com.example.photoframepractice

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var currentimage = 0
    lateinit var images: ImageView
    var actressnames = arrayOf(
        "Deepika Padukone",
        "Alia Bhatt",
        "Shahid Kapoor",
        "Shraddha Kapoor",
        "Sidharth Malhotra"
    )
    val actressdesc = arrayOf(
        "Deepika Padukone is a globally recognized" +
                " Indian actress and former model, daughter of badminton legend Prakash" +
                " Padukone, known for starring in major Bollywood hits like Piku, Padmaavat," +
                " and Pathaan",
        "Alia Bhatt is a prominent British-Indian actress known for versatile" +
                " roles in Hindi films like Gully Boy, Raazi, and Gangubai Kathiawadi," +
                " debuting in Student of the Year (2012) and becoming one of India's highest-paid actors",
        "Shahid Kapoor is a prominent Indian Bollywood actor, known for his journey from" +
                " a background dancer to a leading star, celebrated for his good looks, exceptional" +
                " dancing, and versatility " +
                "in playing both romantic and intense roles in films like Jab We Met, Haider, Padmaavat",
        "Shraddha Kapoor is a" +
                " popular Indian actress and singer known for her versatile roles in Bollywood, rising to fame with the" +
                " hit film Aashiqui 2 (2013) after debuting in Teen Patti (2010)." +
                " Born into a film family",
        "Sidharth Malhotra is a prominent Indian actor and former model, " +
                "known for his striking looks and versatile roles in Bollywood films," +
                " who debuted in Student of the Year (2012) and gained acclaim for " +
                "films like Ek Villain, Kapor & Sons"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val prevbutton = findViewById<ImageButton>(R.id.prevbtn)
        val nextbutton = findViewById<ImageButton>(R.id.nextbtn)
        val nametext = findViewById<TextView>(R.id.nametext)
        val descriptiontext = findViewById<TextView>(R.id.descrtext)

        prevbutton.setOnClickListener {
            val iscurrentimagestring = "pic$currentimage"
            val iscurrentimageint =this.resources.getIdentifier(iscurrentimagestring, "id", packageName)
            images = findViewById(iscurrentimageint)
            images.alpha = 0f
            currentimage = (5 + currentimage - 1) % 5
            val isimagetoshowstring = "pic$currentimage"
            val isimagetoshowint =this.resources.getIdentifier(isimagetoshowstring, "id", packageName)
            images = findViewById(isimagetoshowint)
            images.alpha = 1f
            nametext.text=actressnames[currentimage]
            descriptiontext.text=actressdesc[currentimage]
        }
        nextbutton.setOnClickListener {
            val iscurrentimagestring = "pic$currentimage"
            val iscurrentimageint =this.resources.getIdentifier(iscurrentimagestring, "id", packageName)
            images = findViewById(iscurrentimageint)
            images.alpha = 0f
            currentimage = (5 + currentimage + 1) % 5
            val isimagetoshowstring = "pic$currentimage"
            val isimagetoshowint = this.resources.getIdentifier(isimagetoshowstring, "id", packageName)
            images = findViewById(isimagetoshowint)
            images.alpha = 1f
            nametext.text=actressnames[currentimage]
            descriptiontext.text=actressdesc[currentimage]
        }
    }
}