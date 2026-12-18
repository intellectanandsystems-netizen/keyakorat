package com.example.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class PlacementModel(val companyName: String, val role: String, val packageLPA: String, val driveDate: String, val eligibility: String)

class PlacementCellActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_placement_cell)

        val placementList = listOf(
            PlacementModel("Google", "Software Engineer", "₹ 24 LPA", "10 Jan 2027", "CGPA > 8.0"),
            PlacementModel("Microsoft", "Android Developer", "₹ 20 LPA", "15 Jan 2027", "CGPA > 7.5"),
            PlacementModel("Amazon", "SDE-1", "₹ 22 LPA", "20 Jan 2027", "CGPA > 7.5"),
            PlacementModel("Infosys", "Systems Engineer", "₹ 6.5 LPA", "02 Feb 2027", "CGPA > 6.0")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.rvPlacements)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = PlacementAdapter(placementList)
    }

    class PlacementAdapter(private val list: List<PlacementModel>) : RecyclerView.Adapter<PlacementAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val company: TextView = view.findViewById(R.id.tvCompanyName)
            val role: TextView = view.findViewById(R.id.tvJobRole)
            val pkg: TextView = view.findViewById(R.id.tvPackage)
            val date: TextView = view.findViewById(R.id.tvDriveDate)
            val eligibility: TextView = view.findViewById(R.id.tvEligibility)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_placement, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = list[position]
            holder.company.text = item.companyName
            holder.role.text = "Role: ${item.role}"
            holder.pkg.text = "Package: ${item.packageLPA}"
            holder.date.text = "Drive Date: ${item.driveDate}"
            holder.eligibility.text = "Eligibility: ${item.eligibility}"
        }

        override fun getItemCount() = list.size
    }
}
