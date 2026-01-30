package com.puneet.devtrack.achievements

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class AchievementsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_achievements)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerAchievements)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val achievements = listOf(

            AchievementModel(
                title = "Smart India Hackathon (SIH) 2025 – Software Edition Winner 🏆",
                description = "Winner of national-level Smart India Hackathon for innovative software solution",
                tags = "National Hackathon • Software • Team Project"
            ),

            AchievementModel(
                title = "SaMeRa 2.0 – TechNova Competition (1st Position)",
                description = "Secured first position in TechNova competition for technical innovation and execution",
                tags = "Competition • Innovation • Teamwork"
            ),

            AchievementModel(
                title = "GDGC BNCET – Social Media Organizer",
                description = "Managed and promoted Google Developer Group events and activities during 2024–25",
                tags = "Community • Social Media • Tech Events"
            ),

            AchievementModel(
                title = "GenAI Hackathon Participation (Lucknow)",
                description = "Participated in Generative AI hackathon focused on AI-driven solutions",
                tags = "AI • Hackathon • Learning"
            )
        )


        recyclerView.adapter = AchievementsAdapter(achievements)
    }
}
