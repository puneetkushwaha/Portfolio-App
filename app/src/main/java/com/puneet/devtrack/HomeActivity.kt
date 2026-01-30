package com.puneet.devtrack

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import com.puneet.devtrack.databinding.ActivityHomeBinding
import com.puneet.devtrack.projects.ProjectsActivity
import com.puneet.devtrack.skills.SkillsActivity
import com.puneet.devtrack.experience.ExperienceActivity
import com.puneet.devtrack.education.EducationActivity
import com.puneet.devtrack.achievements.AchievementsActivity
import com.puneet.devtrack.certifications.CertificationsActivity
import com.puneet.devtrack.contact.ContactActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Open drawer
        binding.menuBtn.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }

        // Hero buttons
        binding.profileHero.resumeBtn.setOnClickListener {
            openResume()
        }

        binding.profileHero.contactBtn.setOnClickListener {
            openContactSafe()
        }

        // Sidebar navigation
        binding.navigationView.setNavigationItemSelectedListener { item ->

            binding.drawerLayout.closeDrawer(GravityCompat.START)

            when (item.itemId) {

                R.id.menu_projects ->
                    startActivity(Intent(this, ProjectsActivity::class.java))

                R.id.menu_skills ->
                    startActivity(Intent(this, SkillsActivity::class.java))

                R.id.menu_experience ->
                    startActivity(Intent(this, ExperienceActivity::class.java))

                R.id.menu_education ->
                    startActivity(Intent(this, EducationActivity::class.java))

                R.id.menu_certifications ->
                    startActivity(Intent(this, CertificationsActivity::class.java))

                R.id.menu_achievements ->
                    startActivity(Intent(this, AchievementsActivity::class.java))

                R.id.menu_contact ->
                    openContactSafe()
            }
            true
        }
    }

    private fun openContactSafe() {
        try {
            startActivity(Intent(this, ContactActivity::class.java))
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Contact screen error: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun openResume() {
        try {
            val uri = Uri.parse("android.resource://$packageName/${R.raw.resume}")
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            startActivity(Intent.createChooser(intent, "Open Resume"))
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "No PDF viewer found. Please install one.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
