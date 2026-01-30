package com.puneet.devtrack.education

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class EducationAdapter(
    private val list: List<EducationModel>
) : RecyclerView.Adapter<EducationAdapter.EduViewHolder>() {

    inner class EduViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val degree: TextView = view.findViewById(R.id.txtDegree)
        val institute: TextView = view.findViewById(R.id.txtInstitute)
        val duration: TextView = view.findViewById(R.id.txtDuration)
        val desc: TextView = view.findViewById(R.id.txtDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EduViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_education, parent, false)
        return EduViewHolder(view)
    }

    override fun onBindViewHolder(holder: EduViewHolder, position: Int) {
        val edu = list[position]
        holder.degree.text = edu.degree
        holder.institute.text = edu.institute
        holder.duration.text = edu.duration
        holder.desc.text = edu.description
    }

    override fun getItemCount(): Int = list.size
}
