package com.puneet.devtrack.skills

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class SkillsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_skills)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerSkills)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val skills = listOf(
            SkillModel("Android Development", "Kotlin, Java, Android SDK, XML"),
            SkillModel("Programming Languages", "Kotlin, Java, Python"),
            SkillModel("Web Technologies", "HTML, CSS, JavaScript"),
            SkillModel("Frameworks & Tools", "Firebase, Git, GitHub"),
            SkillModel("AI / ML", "APIs, AI Integration, Automation"),
            SkillModel("Other Skills", "Problem Solving, Debugging, UI Design")
        )

        recyclerView.adapter = SkillsAdapter(skills)
    }
}
