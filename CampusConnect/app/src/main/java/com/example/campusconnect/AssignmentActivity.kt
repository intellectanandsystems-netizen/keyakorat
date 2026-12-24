package com.example.campusconnect

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class AssignmentItem(
    val subject: String,
    val title: String,
    val description: String,
    val assignedDate: String,
    val deadline: String,
    val faculty: String,
    val marks: Int,
    val instructions: String,
    val status: String
)

class AssignmentActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_assignment)

        val assignmentList = listOf(

            AssignmentItem(
                "Android Development",
                "Android App Project",
                "Develop a college management application.",
                "10 December 2026",
                "20 December 2026",
                "Prof. Sharma",
                20,
                "Submit project with screenshots.",
                "Pending"
            ),

            AssignmentItem(
                "Java Programming",
                "OOP Concepts",
                "Demonstrate inheritance and polymorphism.",
                "08 December 2026",
                "18 December 2026",
                "Prof. Patel",
                15,
                "Submit Java source code.",
                "Submitted"
            ),

            AssignmentItem(
                "Database Management",
                "SQL Queries",
                "Perform SQL operations on student database.",
                "12 December 2026",
                "22 December 2026",
                "Prof. Shah",
                25,
                "Submit SQL file.",
                "Pending"
            ),

            AssignmentItem(
                "Python Programming",
                "Python Mini Project",
                "Create a simple Python application.",
                "05 December 2026",
                "16 December 2026",
                "Prof. Mehta",
                20,
                "Submit Python source code.",
                "Overdue"
            ),

            AssignmentItem(
                "Software Engineering",
                "SRS Documentation",
                "Prepare software requirement specification.",
                "10 December 2026",
                "25 December 2026",
                "Prof. Desai",
                30,
                "Submit PDF documentation.",
                "Submitted"
            ),

            AssignmentItem(
                "Computer Networks",
                "Network Topologies",
                "Explain different network topologies.",
                "13 December 2026",
                "23 December 2026",
                "Prof. Joshi",
                15,
                "Submit handwritten or PDF work.",
                "Pending"
            ),

            AssignmentItem(
                "Operating System",
                "Linux Commands",
                "Perform basic Linux commands and shell operations.",
                "09 December 2026",
                "19 December 2026",
                "Prof. Mehta",
                20,
                "Submit practical screenshots.",
                "Submitted"
            ),

            AssignmentItem(
                "Web Development",
                "HTML & CSS Project",
                "Design a responsive website using HTML and CSS.",
                "14 December 2026",
                "27 December 2026",
                "Prof. Shah",
                25,
                "Submit website files.",
                "Pending"
            ),

            AssignmentItem(
                "Data Structures",
                "Sorting Algorithms",
                "Implement sorting algorithms using programming.",
                "07 December 2026",
                "21 December 2026",
                "Prof. Patel",
                20,
                "Submit program and output.",
                "Overdue"
            ),

            AssignmentItem(
                "Mathematics",
                "Statistical Problems",
                "Solve numerical problems based on statistics.",
                "15 December 2026",
                "29 December 2026",
                "Prof. Sharma",
                15,
                "Submit solved questions.",
                "Submitted"
            ),

            AssignmentItem(
                "Cyber Security",
                "Security Assignment",
                "Explain common cyber security threats.",
                "16 December 2026",
                "30 December 2026",
                "Prof. Joshi",
                20,
                "Submit PDF report.",
                "Pending"
            ),

            AssignmentItem(
                "Environmental Studies",
                "Environment Report",
                "Prepare a report on environmental protection.",
                "12 December 2026",
                "28 December 2026",
                "Prof. Desai",
                15,
                "Submit report in PDF format.",
                "Submitted"
            )
        )

        val recyclerView =
            findViewById<RecyclerView>(R.id.rvAssignments)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter =
            AssignmentAdapter(assignmentList)
    }

    class AssignmentAdapter(
        private val list: List<AssignmentItem>
    ) : RecyclerView.Adapter<AssignmentAdapter.AssignmentViewHolder>() {

        class AssignmentViewHolder(itemView: View) :
            RecyclerView.ViewHolder(itemView) {

            val subject: TextView =
                itemView.findViewById(R.id.tvAssignmentSubject)

            val title: TextView =
                itemView.findViewById(R.id.tvAssignmentTitle)

            val description: TextView =
                itemView.findViewById(R.id.tvDescription)

            val assignedDate: TextView =
                itemView.findViewById(R.id.tvAssignedDate)

            val deadline: TextView =
                itemView.findViewById(R.id.tvDeadline)

            val faculty: TextView =
                itemView.findViewById(R.id.tvFaculty)

            val marks: TextView =
                itemView.findViewById(R.id.tvMarks)

            val instructions: TextView =
                itemView.findViewById(R.id.tvInstructions)

            val status: TextView =
                itemView.findViewById(R.id.tvStatus)

            val button: Button =
                itemView.findViewById(R.id.btnViewAssignment)
        }

        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): AssignmentViewHolder {

            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_assignment, parent, false)

            return AssignmentViewHolder(view)
        }

        override fun onBindViewHolder(
            holder: AssignmentViewHolder,
            position: Int
        ) {

            val item = list[position]

            holder.subject.text = item.subject
            holder.title.text = item.title
            holder.description.text = item.description

            holder.assignedDate.text =
                "Assigned Date: ${item.assignedDate}"

            holder.deadline.text =
                "Deadline: ${item.deadline}"

            holder.faculty.text =
                "Faculty: ${item.faculty}"

            holder.marks.text =
                "Total Marks: ${item.marks}"

            holder.instructions.text =
                "Instructions: ${item.instructions}"

            holder.status.text =
                "Status: ${item.status}"

            when (item.status) {

                "Submitted" -> {
                    holder.status.setTextColor(
                        android.graphics.Color.rgb(40, 122, 80)
                    )
                }

                "Overdue" -> {
                    holder.status.setTextColor(
                        android.graphics.Color.RED
                    )
                }

                "Pending" -> {
                    holder.status.setTextColor(
                        android.graphics.Color.rgb(214, 138, 40)
                    )
                }
            }

            holder.button.setOnClickListener {
                val context = holder.itemView.context
                val intent = Intent(context, AssignmentSubmissionActivity::class.java).apply {
                    putExtra("title", item.title)
                    putExtra("subject", item.subject)
                    putExtra("deadline", item.deadline)
                    putExtra("instructions", item.instructions)
                }
                context.startActivity(intent)
            }
        }

        override fun getItemCount(): Int {
            return list.size
        }
    }
}
