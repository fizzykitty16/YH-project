package com.example.lab7_fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import android.content.SharedPreferences //from AI prompt marked "*"
import android.widget.Toast

class Screen2 : Fragment() {
    lateinit var viewModel: MyViewModel
    //from AI prompt marked "*":
    private lateinit var prefs: SharedPreferences
    private lateinit var notetxt: EditText
    private lateinit var saveBut: Button
    private lateinit var dateValue: TextView

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        viewModel = activity?.run {
            ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")

        //from AI prompt marked "*":
        prefs = requireActivity().getSharedPreferences("my_app_entries", Context.MODE_PRIVATE)

        val view = inflater.inflate(R.layout.screen2, container, false)
        dateValue = view.findViewById<TextView>(R.id.dateText) //the date display
        notetxt = view.findViewById<EditText>(R.id.editValue) //note's text field
        notetxt.isFocusable = true
        val clearBut = view.findViewById<Button>(R.id.clearBut) //clear note text button
        clearBut.setOnClickListener {
            notetxt.setText("")
        }
        saveBut = view.findViewById<Button>(R.id.saveBut) //save note text button
        saveBut.setOnClickListener {
            if(prefs.getInt("entry_count", 0) <=5) {
                saveNoteEntry()
                Toast.makeText(requireContext(), "Note saved.", Toast.LENGTH_LONG).show()
            }
        }

        val selectedDateObserver = Observer<String> { newValue ->
            Log.d("Screen2", "observed: $newValue")
            dateValue.visibility = View.VISIBLE
            dateValue.text = newValue //updates the date whenever new date selected on screen1
        }
        viewModel.selectedDate.observe(viewLifecycleOwner, selectedDateObserver)

        return view
    }

    //parts of this function are adapted from AI prompt marked "*":
    private fun saveNoteEntry() {
        Log.d("Screen2", "saveNoteEntry() called")
        val noteDate = dateValue.text
        val notetxt = notetxt.text.toString()

        val entryCount = prefs.getInt("entry_count", 0)
        val newEntryId = entryCount + 1
        Log.d("Screen2", "vals declared")

        if (entryCount >= 6) {
            //code for toast found at https://medium.com/@sgr5844/implementing-toast-messages-in-android-using-kotlin-1be1f236a23a
            Toast.makeText(requireContext(), "Max number of entries reached", Toast.LENGTH_LONG).show()
            return
        }
        Log.d("Screen2", "passed if-statement")

        prefs.edit()
            .putInt("entry_count", newEntryId)
            .putString("entry_${newEntryId}_date", noteDate.toString())
            .putString("entry_${newEntryId}_text", notetxt)
            .apply() //used this instead of .commit() because that's used for when you *need* to know if the operation was successful or not
        //^^^ e.g. in the case where you *must* save a username + password before continuing to the next screen
        //^^^ in this app, nothing depends on whether the preferences were updated or not
        Log.d("Screen2", "prefs stored")
        //end of AI-assisted code block "*"
    }
}