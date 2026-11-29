package com.example.lab7_fragments

import android.content.Context
import android.content.SharedPreferences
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

class Screen3 : Fragment() {
    lateinit var viewModel: MyViewModel
    //from AI prompt marked "*":
    lateinit var prefs: SharedPreferences
    lateinit var note_entries: TextView
    lateinit var delButton: Button

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        viewModel = activity?.run {
            ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")

        //from AI prompt marked "*":
        prefs = requireActivity().getSharedPreferences("my_app_entries", Context.MODE_PRIVATE)

        val view = inflater.inflate(R.layout.screen3, container, false)

        return view
    }

    //from AI output marked "**":
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        note_entries = view.findViewById<TextView>(R.id.noteEntriesDisplay)
        delButton = view.findViewById<Button>(R.id.delButton)
        delButton.setOnClickListener {
            note_entries.text = "" //clear the TextView
            prefs.edit().clear().commit()
        }

        displayEntries()
    }

    //from AI output marked "**":
    override fun onResume() {
        super.onResume()

        displayEntries()
    }

    //from AI output marked "**":
    private fun displayEntries() {
        val entryCount = prefs.getInt("entry_count", 0)
        val builder = StringBuilder()

        for (id in 1..entryCount) {
            val date = prefs.getString("entry_${id}_date", "") ?: ""
            val text = prefs.getString("entry_${id}_text", "") ?: ""

            builder.append("$date\n$text")

            if (id < entryCount) {
                builder.append("\n\n")
            }
        }

        note_entries.text = builder.toString()
    }
}