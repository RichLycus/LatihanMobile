package com.example.formmaster

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageButton
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class FormAdapter(
    private val formList: List<FormEntry>,
    private val onDeleteClick: (FormEntry) -> Unit
) : RecyclerView.Adapter<FormAdapter.FormViewHolder>() {

    class FormViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvEmail: TextView = view.findViewById(R.id.tvEmail)
        val tvPhone: TextView = view.findViewById(R.id.tvPhone)
        val tvAddress: TextView = view.findViewById(R.id.tvAddress)
        val tvMessage: TextView = view.findViewById(R.id.tvMessage)
        val tvCreatedAt: TextView = view.findViewById(R.id.tvCreatedAt)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
        val cardView: CardView = view.findViewById(R.id.cardView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FormViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_form_entry, parent, false)
        return FormViewHolder(view)
    }

    override fun onBindViewHolder(holder: FormViewHolder, position: Int) {
        val formEntry = formList[position]
        
        holder.tvName.text = formEntry.name
        holder.tvEmail.text = formEntry.email
        holder.tvPhone.text = formatPhoneNumber(formEntry.phone)
        holder.tvAddress.text = formEntry.address
        holder.tvCreatedAt.text = formatDate(formEntry.createdAt)
        
        // Show/hide message
        if (formEntry.message.isNotEmpty()) {
            holder.tvMessage.visibility = View.VISIBLE
            holder.tvMessage.text = formEntry.message
        } else {
            holder.tvMessage.visibility = View.GONE
        }
        
        // Delete button click listener
        holder.btnDelete.setOnClickListener {
            onDeleteClick(formEntry)
        }
        
        // Animate card
        animateCard(holder.cardView)
    }

    override fun getItemCount(): Int = formList.size

    private fun formatPhoneNumber(phone: String): String {
        val cleaned = phone.replace("[^0-9]".toRegex(), "")
        return when {
            cleaned.length <= 4 -> cleaned
            cleaned.length <= 8 -> "${cleaned.substring(0, 4)}-${cleaned.substring(4)}"
            else -> "${cleaned.substring(0, 4)}-${cleaned.substring(4, 8)}-${cleaned.substring(8)}"
        }
    }

    private fun formatDate(dateString: String): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            val outputFormat = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
            val date = inputFormat.parse(dateString)
            outputFormat.format(date ?: Date())
        } catch (e: Exception) {
            dateString
        }
    }

    private fun animateCard(cardView: CardView) {
        val animation = AnimationUtils.loadAnimation(cardView.context, android.R.anim.fade_in)
        cardView.startAnimation(animation)
    }
}