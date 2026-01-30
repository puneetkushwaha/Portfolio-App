package com.puneet.devtrack.achievements

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class AchievementsAdapter(
    private val list: List<AchievementModel>
) : RecyclerView.Adapter<AchievementsAdapter.AchViewHolder>() {

    inner class AchViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.txtAchTitle)
        val desc: TextView = view.findViewById(R.id.txtAchDesc)
        val tags: TextView = view.findViewById(R.id.txtAchTags)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AchViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_achievement, parent, false)
        return AchViewHolder(view)
    }

    override fun onBindViewHolder(holder: AchViewHolder, position: Int) {
        val item = list[position]
        holder.title.text = item.title
        holder.desc.text = item.description
        holder.tags.text = item.tags
    }

    override fun getItemCount(): Int = list.size
}
