package com.puneet.devtrack.certifications

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class CertificationsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_certifications)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerCertifications)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val certifications = listOf(

            CertificationModel(
                title = "Winner – Smart India Hackathon 2025",
                issuer = "Ministry of Education, AICTE, MoE’s Innovation Cell",
                year = "Dec 2025",
                description = "National-level hackathon winner for innovative problem-solving and software solution."
            ),

            CertificationModel(
                title = "Participation – Smart India Hackathon 2025",
                issuer = "Ministry of Education, AICTE, MoE’s Innovation Cell",
                year = "Dec 2025",
                description = "Participated in SIH 2025, contributing to idea development and technical implementation."
            ),

            CertificationModel(
                title = "Participation – Hack with Uttar Pradesh 2025",
                issuer = "Chandigarh University, Technology Business Incubator",
                year = "Nov 2025",
                description = "Participated in state-level hackathon focused on innovation and entrepreneurship."
            ),

            CertificationModel(
                title = "1st Position – TechNova (SaMeRa 2.0)",
                issuer = "BNCET, Lucknow",
                year = "2024",
                description = "Secured first position in TechNova competition for technical innovation and execution."
            ),

            CertificationModel(
                title = "Delta – Full Stack Web Development",
                issuer = "Apna College",
                year = "2024",
                description = "Completed full stack web development training covering frontend, backend and databases."
            ),

            CertificationModel(
                title = "Data Science Training",
                issuer = "Internshala Trainings",
                year = "2024",
                description = "Completed data science training focusing on analysis, visualization and practical projects."
            ),

            CertificationModel(
                title = "GDGC Organizer (Social Media)",
                issuer = "GDGC BNCET",
                year = "2024 – 25",
                description = "Handled social media activities and promotions for GDGC community events."
            ),

            CertificationModel(
                title = "Participation – GenAI Hackathon",
                issuer = "Community, Lucknow",
                year = "Nov 2025",
                description = "Participated in Generative AI hackathon focused on AI-based solutions."
            ),

            CertificationModel(
                title = "Web Technologies Training",
                issuer = "Softpro India",
                year = "2024",
                description = "Completed training in web technologies including HTML, CSS, JavaScript and basics of backend."
            ),

            CertificationModel(
                title = "Data Science with Python Bootcamp",
                issuer = "LetsUpgrade",
                year = "2024",
                description = "Hands-on bootcamp covering Python, data analysis and machine learning basics."
            ),

            CertificationModel(
                title = "IDEATHON 2024 – Participation",
                issuer = "IEEE BNCET",
                year = "2024",
                description = "Participated in ideathon focusing on innovative ideas and problem solving."
            )
        )


        recyclerView.adapter = CertificationsAdapter(certifications)
    }
}
