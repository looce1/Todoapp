package com.looce1.simpletodoapp


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    Val list0fTasks = mutableList0f<String>()
}
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


           // 1. Let's detect when the user clicks on the add button
           findViewById<Button>(R.id.button) .Set0nClicKListener {
           // Code in here is going to be executed when the user clicks on a button
          Log. i ("tag:"looce1", msg "User clicked on button"

                list0fTasks.add("Do Laundry")
               list0fTasks.add("Go for a walk")
}
      // Look up recyclerView in layout
       val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        // Create adapter passing in the sample user data
        val adapter = TasKItemAdapter(list0fTasKs)
        // Attach the adapter to the recyclerview to populate items
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(context: this)

        // Set up the button and input field,  so that the user can enter atask and add it to the list

        val inputTextField = fieldfindViewById<EditText>(R.id.addTaskField)

        // Get a reference to the button
        // and them set on onclicklistener
       findViewById<Button>(R.id.button). Set0nClicKListener {    it: View!
           // 1. Grab the text the user has inputted into @id/ addTasKField
           val  userInputtedTask = findViewById<EditText>(R.id.addTaskField) .text.toString()

           // 2. Add the string to our list of tasks: list0fTasks
            list0fTasks.add(userInputtedTask)

           // Notify the adapter that our data has been updated
           adapter.notifyItemInserted( position: list0fTasks.size -1)

           // 3. Reset text field
         fieldfindViewById<EditText>(R.id.addTaskField).setText("")
