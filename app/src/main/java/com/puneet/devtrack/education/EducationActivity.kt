package com.puneet.devtrack.education

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class EducationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_education)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerEducation)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val educationList = listOf(

            EducationModel(
                degree = "Bachelor of Technology in Computer Science & Engineering",
                institute = "Dr. A.P.J. Abdul Kalam Technical University, Uttar Pradesh, India",
                duration = "2023 – 2026",
                description = "Pursuing B.Tech with focus on computer science fundamentals, software development and practical implementation."
            ),

            EducationModel(
                degree = "Diploma in Civil Engineering (68%)",
                institute = "SIMT College (BTEUP), Lucknow, India",
                duration = "2020 – 2023",
                description = "Completed diploma with emphasis on engineering fundamentals, project work and technical documentation."
            ),

            EducationModel(
                degree = "Class 10 (PCM) – 70%",
                institute = "UP Board, Uttar Pradesh, India",
                duration = "2019 – 2020",
                description = "Completed secondary education with focus on Physics, Chemistry and Mathematics."
            )
        )


        recyclerView.adapter = EducationAdapter(educationList)
    }
}
