package com.puneet.devtrack.certifications

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.puneet.devtrack.R

class CertificationsAdapter(
    private val list: List<CertificationModel>
) : RecyclerView.Adapter<CertificationsAdapter.CertViewHolder>() {

    inner class CertViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.txtCertTitle)
        val issuer: TextView = view.findViewById(R.id.txtCertIssuer)
        val year: TextView = view.findViewById(R.id.txtCertYear)
        val desc: TextView = view.findViewById(R.id.txtCertDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CertViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_certification, parent, false)
        return CertViewHolder(view)
    }

    override fun onBindViewHolder(holder: CertViewHolder, position: Int) {
        val cert = list[position]
        holder.title.text = cert.title
        holder.issuer.text = cert.issuer
        holder.year.text = cert.year
        holder.desc.text = cert.description
    }

    override fun getItemCount(): Int = list.size
}
