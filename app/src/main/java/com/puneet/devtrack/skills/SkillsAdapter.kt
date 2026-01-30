package com.puneet.devtrack.skills

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class SkillsAdapter(
    private val list: List<SkillModel>
) : RecyclerView.Adapter<SkillsAdapter.SkillViewHolder>() {

    inner class SkillViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.txtSkillTitle)
        val desc: TextView = view.findViewById(R.id.txtSkillDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SkillViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_skill, parent, false)
        return SkillViewHolder(view)
    }

    override fun onBindViewHolder(holder: SkillViewHolder, position: Int) {
        val skill = list[position]
        holder.title.text = skill.title
        holder.desc.text = skill.description
    }

    override fun getItemCount(): Int = list.size
}
