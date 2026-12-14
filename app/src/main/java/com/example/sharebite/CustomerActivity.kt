package com.example.sharebite

import android.database.DatabaseErrorHandler
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.textfield.TextInputEditText

class CustomerActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var customerAdapter: CustomerAdapter
    private lateinit var etCname: TextInputEditText
    private lateinit var etCity: TextInputEditText
    private lateinit var btnSaveCustomer: Button
    private lateinit var btnClearForm: Button
    private lateinit var tvFormTitle: TextView
    private lateinit var tvCount: TextView
    private lateinit var tvEmptyList: TextView
    private lateinit var rvCustomers: RecyclerView

    private var selectedCustomerCid: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_customer)

        val mainLayout = findViewById<View>(R.id.customer_main)
        ViewCompat.setOnApplyWindowInsetsListener(mainLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dbHelper =  DatabaseHelper(this)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        etCname = findViewById(R.id.etCname)
        etCity = findViewById(R.id.etCity)
        btnSaveCustomer = findViewById(R.id.btnSaveCustomer)
        btnClearForm = findViewById(R.id.btnClearForm)
        tvFormTitle = findViewById(R.id.tvFormTitle)
        tvCount = findViewById(R.id.tvCount)
        tvEmptyList = findViewById(R.id.tvEmptyList)
        rvCustomers = findViewById(R.id.rvCustomers)

        setupRecyclerView()

        btnSaveCustomer.setOnClickListener {
            saveOrUpdateCustomer()
        }

        btnClearForm.setOnClickListener {
            clearForm()
        }

        loadCustomerList()
    }

    private fun setupRecyclerView() {
        rvCustomers.layoutManager = LinearLayoutManager(this)
        customerAdapter = CustomerAdapter(
            customerList = emptyList(),
            onEditClick = { customer ->
                populateFormForEdit(customer)
            },
            onDeleteClick = { customer ->
                confirmDeleteCustomer(customer)
            }
        )
        rvCustomers.adapter = customerAdapter
    }

    private fun loadCustomerList() {
        val customers = dbHelper.getAllCustomers()
        customerAdapter.updateData(customers)

        tvCount.text = "Total: ${customers.size}"

        if (customers.isEmpty()) {
            tvEmptyList.visibility = View.VISIBLE
            rvCustomers.visibility = View.GONE
        } else {
            tvEmptyList.visibility = View.GONE
            rvCustomers.visibility = View.VISIBLE
        }
    }

    private fun saveOrUpdateCustomer() {
        val name = etCname.text.toString().trim()
        val city = etCity.text.toString().trim()

        if (name.isEmpty()) {
            etCname.error = "Customer name is required"
            etCname.requestFocus()
            return
        }

        if (city.isEmpty()) {
            etCity.error = "City is required"
            etCity.requestFocus()
            return
        }

        val cid = selectedCustomerCid
        if (cid == null) {
            // INSERT (Create)
            val result = dbHelper.insertCustomer(name, city)
            if (result != -1L) {
                Toast.makeText(this, "Customer added successfully (CID: $result)", Toast.LENGTH_SHORT).show()
                clearForm()
                loadCustomerList()
            } else {
                Toast.makeText(this, "Failed to add customer", Toast.LENGTH_SHORT).show()
            }
        } else {
            // UPDATE
            val rowsAffected = dbHelper.updateCustomer(cid, name, city)
            if (rowsAffected > 0) {
                Toast.makeText(this, "Customer updated successfully", Toast.LENGTH_SHORT).show()
                clearForm()
                loadCustomerList()
            } else {
                Toast.makeText(this, "Failed to update customer", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun populateFormForEdit(customer: customer) {
        selectedCustomerCid = customer.cid
        etCname.setText(customer.cname)
        etCity.setText(customer.city)
        tvFormTitle.text = "Edit Customer (CID: #${customer.cid})"
        btnSaveCustomer.text = "Update Customer"
    }

    private fun confirmDeleteCustomer(customer: customer) {
        AlertDialog.Builder(this)
            .setTitle("Delete Customer")
            .setMessage("Are you sure you want to delete customer '${customer.cname}' (CID: #${customer.cid})?")
            .setPositiveButton("Delete") { _, _ ->
                val rowsDeleted = dbHelper.deleteCustomer(customer.cid)
                if (rowsDeleted > 0) {
                    Toast.makeText(this, "Customer deleted", Toast.LENGTH_SHORT).show()
                    if (selectedCustomerCid == customer.cid) {
                        clearForm()
                    }
                    loadCustomerList()
                } else {
                    Toast.makeText(this, "Failed to delete customer", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun clearForm() {
        selectedCustomerCid = null
        etCname.text?.clear()
        etCity.text?.clear()
        etCname.error = null
        etCity.error = null
        tvFormTitle.text = "Add New Customer"
        btnSaveCustomer.text = "Add Customer"
    }
}