package com.puneet.devtrack.projects

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class ProjectsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_projects)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerProjects)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)

        val projects = listOf(
            ProjectModel(
                "DevTrack",
                "Personal portfolio Android app showcasing profile, resume and projects",
                "Kotlin • Android • ViewBinding • RecyclerView",
                "https://github.com/puneetkushwaha/devtrack"
            ),
            ProjectModel(
                "AI Chatbot App",
                "Android chatbot application using AI APIs for conversational responses",
                "Kotlin • Android • REST APIs",
                "https://github.com/puneetkushwaha/ai-chatbot"
            ),
            ProjectModel(
                "Weather Forecast App",
                "Real-time weather forecasting app using public weather APIs",
                "Android • Kotlin • API Integration",
                "https://github.com/puneetkushwaha/weather-app"
            ),
            ProjectModel(
                "Jarvis – AI Desktop Assistant",
                "Personal AI assistant for automation, voice commands and system control",
                "Python • AI • Automation",
                "https://github.com/puneetkushwaha/jarvis-ai"
            ),
            ProjectModel(
                "Chakshura (SIH Winner)",
                "Smart India Hackathon winning project focused on intelligent vision solutions",
                "AI • Computer Vision • Team Project",
                "https://github.com/puneetkushwaha/chakshura"
            ),
            ProjectModel(
                "CSCA Platform",
                "Web-based platform for academic and student-centric operations",
                "Web • Backend • APIs",
                "https://github.com/puneetkushwaha/csca-platform"
            )
        )

        recyclerView.adapter = ProjectAdapter(projects)
    }
}
