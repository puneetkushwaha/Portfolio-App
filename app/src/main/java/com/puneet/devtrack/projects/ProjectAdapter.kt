package com.puneet.devtrack.projects

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class ProjectAdapter(
    private val list: List<ProjectModel>
) : RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder>() {

    inner class ProjectViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.txtTitle)
        val desc: TextView = view.findViewById(R.id.txtDesc)
        val tech: TextView = view.findViewById(R.id.txtTech)
        val github: Button = view.findViewById(R.id.btnGithub)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_project, parent, false)
        return ProjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        val project = list[position]

        holder.title.text = project.title
        holder.desc.text = project.description
        holder.tech.text = project.tech

        holder.github.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(project.githubUrl)
            )
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size

    override fun onViewAttachedToWindow(holder: ProjectViewHolder) {
        super.onViewAttachedToWindow(holder)
        holder.itemView.startAnimation(
            android.view.animation.AnimationUtils.loadAnimation(
                holder.itemView.context,
                R.anim.item_fade_slide
            )
        )
    }
}
