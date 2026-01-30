package com.puneet.devtrack.experience

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class ExperienceAdapter(
    private val list: List<ExperienceModel>
) : RecyclerView.Adapter<ExperienceAdapter.ExpViewHolder>() {

    inner class ExpViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val role: TextView = view.findViewById(R.id.txtRole)
        val company: TextView = view.findViewById(R.id.txtCompany)
        val duration: TextView = view.findViewById(R.id.txtDuration)
        val desc: TextView = view.findViewById(R.id.txtDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_experience, parent, false)
        return ExpViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExpViewHolder, position: Int) {
        val exp = list[position]
        holder.role.text = exp.role
        holder.company.text = exp.company
        holder.duration.text = exp.duration
        holder.desc.text = exp.description
    }

    override fun getItemCount(): Int = list.size
}
