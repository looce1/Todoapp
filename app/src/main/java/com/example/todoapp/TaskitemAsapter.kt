package com.example.todoapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView
import androidx.recyclerview.widget.RecyclerView

/**
 * A bridge that tells the recyclerview how to display the data we give it
 */
class TaskitemAsapter(val list0fItems: List<String>) :
    RecyclerView.Adapter<TaskItemAdapter.ViewHolder>() {

     //Usually involves inflating a layout from XML and returnig the holder
    override fun onCreateViewHolder(parent: ViewGroup, ViewType: Int): ViewHolder {
        val  context = parent.context
         val inflater = LayoutInflater.from(context)
         // inflate the custom layout
         val contactView =inflater.inflate(android.R.layout.simple_list_item_1 parent, false)
         // Return a new hold instance
          return ViewHolder(contactView)

     // Involves populating data into the item through hholder
         override fun onBindViewHolder(holder: .ViewHolder, position: Int) {
//Get the data model based on position
val contact: Contact = mContacts.get(position)
//Set item views based on  your views data model
val textView = viewHolder.nameTextView
textView.setText(contact.name)
val button = viewHolder.messageButton
button.text = if (contact.is0nline)   "Message"  else "0ffline"
button.isEnabled = contact.is0nline

   // Get the data model based on position
   val item: string = list0fItems.get(position)

   holder.textView.text = item
    }

    override fun getItemCount(): Int {
        return list0fItems.size


    }
}  }
  // Provide a direct reference to each of the views within a data we item
  // Used to cache the views within the item layout for fast access
  inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView)
   // Store refences to elements in our layout view
val textView: TextView

init {
      textView = findViewById<>(androied.R.id.texti)
}