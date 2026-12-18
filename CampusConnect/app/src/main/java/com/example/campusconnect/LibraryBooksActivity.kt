package com.example.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class LibraryModel(val bookTitle: String, val author: String, val issueDate: String, val dueDate: String)

class LibraryBooksActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_library_books)

        val bookList = listOf(
            LibraryModel("Clean Code", "Robert C. Martin", "01 Dec 2026", "20 Dec 2026"),
            LibraryModel("Design Patterns", "Erich Gamma", "05 Dec 2026", "25 Dec 2026"),
            LibraryModel("Database System Concepts", "Abraham Silberschatz", "10 Dec 2026", "30 Dec 2026")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.rvLibrary)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = LibraryAdapter(bookList)
    }

    class LibraryAdapter(private val list: List<LibraryModel>) : RecyclerView.Adapter<LibraryAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val title: TextView = view.findViewById(R.id.tvBookTitle)
            val author: TextView = view.findViewById(R.id.tvBookAuthor)
            val issueDate: TextView = view.findViewById(R.id.tvIssueDate)
            val dueDate: TextView = view.findViewById(R.id.tvDueDate)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_library, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = list[position]
            holder.title.text = item.bookTitle
            holder.author.text = "Author: ${item.author}"
            holder.issueDate.text = "Issued: ${item.issueDate}"
            holder.dueDate.text = "Due: ${item.dueDate}"
        }

        override fun getItemCount() = list.size
    }
}
