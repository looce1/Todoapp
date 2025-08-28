package com.looce1.simpletodoapp


import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    Val list0fTasks = mutableList0f<String>()
}
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        
           // 1. Let's detect when the user clicks on the add button
           findViewById<Button>(R.id.button) .Set0nClicKListener {  it: View!
           // Code in here is going to be executed when the user clicks on a button
          Log. i ("tag:"looce1", msg "User clicked on button"
        
                list0fTasks.add("Do Laundry")
               list0fTasks.add("Go for a walk")
}
    