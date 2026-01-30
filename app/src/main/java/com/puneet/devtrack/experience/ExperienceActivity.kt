package com.puneet.devtrack.experience

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class ExperienceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_experience)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerExperience)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val experienceList = listOf(

            ExperienceModel(
                role = "Web Development Intern",
                company = "CodeVirus Security Pvt. Ltd. • Lucknow, India (On-site)",
                duration = "Jan 2026 – Apr 2026",
                description = "• Worked on company-assigned web development projects and real-time tasks with strong focus on clean delivery\n" +
                        "• Supported UI/UX improvements and handled full-stack development tasks including frontend changes and API integration\n" +
                        "• Collaborated with the technical team to complete tasks within deadlines and ensure smooth deployment readiness\n" +
                        "• Maintained project documentation and performed basic testing to validate features and reduce issues\n" +
                        "• Gathered and refined requirements based on technical needs and project goals during implementation"
            ),

            ExperienceModel(
                role = "Co-lead",
                company = "Aarambh • Lucknow, India",
                duration = "Nov 2024 – Present",
                description = "• Organized events and workshops focused on learning in Web Development and UI/UX Design\n" +
                        "• Collaborated with team members to plan sessions, manage activities, and support participants\n" +
                        "• Helped community members with project building and technical learning guidance"
            ),

            ExperienceModel(
                role = "Social Media Manager",
                company = "GDG (Google Developer Groups) • Lucknow, India",
                duration = "Sep 2024 – Nov 2024",
                description = "• Managed content creation and promotion across social media platforms for GDG community activities\n" +
                        "• Increased event engagement and improved online visibility through consistent posting and announcements\n" +
                        "• Supported community-building initiatives and tech event promotions with the core team"
            )
        )


        recyclerView.adapter = ExperienceAdapter(experienceList)
    }
}
