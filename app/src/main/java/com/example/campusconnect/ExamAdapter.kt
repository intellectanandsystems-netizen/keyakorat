
package com.example.campusconnect

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ExamAdapter(
    private val examList: List<ExamModel>
) : RecyclerView.Adapter<ExamAdapter.ExamViewHolder>() {

    class ExamViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val subject: TextView =
            itemView.findViewById(R.id.tvSubject)

        val date: TextView =
            itemView.findViewById(R.id.tvExamDate)

        val time: TextView =
            itemView.findViewById(R.id.tvExamTime)

        val seat: TextView =
            itemView.findViewById(R.id.tvSeatNumber)

        val venue: TextView =
            itemView.findViewById(R.id.tvVenue)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ExamViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_exam, parent, false)

        return ExamViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ExamViewHolder,
        position: Int
    ) {

        val exam = examList[position]

        holder.subject.text = exam.subject
        holder.date.text = "Date: ${exam.date}"
        holder.time.text = "Time: ${exam.time}"
        holder.seat.text = "Seat Number: ${exam.seatNumber}"
        holder.venue.text = "Venue: ${exam.venue}"
    }

    override fun getItemCount(): Int {
        return examList.size
    }
}
