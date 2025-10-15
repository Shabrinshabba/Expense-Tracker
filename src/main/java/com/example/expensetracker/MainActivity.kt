package com.example.expensetracker

import android.os.Bundle
import android.app.AlertDialog
import android.widget.Button
import android.widget.EditText
import java.text.SimpleDateFormat
import java.util.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetracker.databinding.ActivityMainBinding // <--- Critical Import

class MainActivity : AppCompatActivity() {
    // ... (existing code for binding, adapter, transactions, nextId)
    private lateinit var binding: ActivityMainBinding
    private lateinit var transactionAdapter: TransactionAdapter
    private var transactions: MutableList<Transaction> = mutableListOf()
    private var nextId = 5 // Start ID after sample data

    private fun setupRecyclerView() {
        transactionAdapter = TransactionAdapter(transactions)

        // FIX: Access RecyclerView, layoutManager, and adapter via binding (Lines 34, 36, 37)
        binding.recyclerViewTransactions.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = transactionAdapter
        }
    }

    private fun loadSampleData() {
        // These transactions require the 'type' and 'date' parameters
        transactions.add(Transaction(1, "Initial Deposit", 5000.0, "Income", "2024-09-01"))
        transactions.add(Transaction(2, "Groceries", -550.0, "Expense", "2024-09-02"))
        transactions.add(Transaction(3, "Freelance Work", 1200.0, "Income", "2024-09-05"))
        transactions.add(Transaction(4, "Rent Payment", -2500.0, "Expense", "2024-09-07"))
    }

    private fun updateSummary() {
        val totalIncome = transactions.filter { it.amount > 0 }.sumOf { it.amount }
        val totalExpense = transactions.filter { it.amount < 0 }.sumOf { it.amount }
        val balance = totalIncome + totalExpense

        // FIX: Access views via binding (Lines 55, 56, 57)
        binding.textViewBalance.text = String.format("$%.2f", balance)
        binding.textViewIncome.text = String.format("$%.2f", totalIncome)
        binding.textViewExpense.text = String.format("$%.2f", totalExpense)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadSampleData()
        setupRecyclerView()
        updateSummary()

        binding.floatingActionButton.setOnClickListener {
            // CALL THE NEW FUNCTION HERE
            showAddTransactionDialog()
        }
    }
    private fun showAddTransactionDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_transaction, null)
        val etTitle = dialogView.findViewById<EditText>(R.id.et_title)
        val etAmount = dialogView.findViewById<EditText>(R.id.et_amount)
        val btnAdd = dialogView.findViewById<Button>(R.id.btn_add)

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        btnAdd.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val amountStr = etAmount.text.toString().trim()

            if (title.isEmpty() || amountStr.isEmpty() || amountStr.toDoubleOrNull() == null) {
                Toast.makeText(this, "Please enter a valid title and amount.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountStr.toDouble()
            val type = if (amount > 0) "Income" else "Expense"

            // Get today's date in the format "YYYY-MM-DD"
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val currentDate = dateFormat.format(Date())

            val newTransaction = Transaction(
                id = nextId++,
                title = title,
                amount = amount,
                type = type,
                date = currentDate
            )

            // 1. Add to the list
            transactions.add(0, newTransaction)

            // 2. Notify the adapter
            transactionAdapter.notifyItemInserted(0)

            // 3. Update the summary
            updateSummary()
            binding.recyclerViewTransactions.scrollToPosition(0)

            Toast.makeText(this, "$type Added: ${String.format("$%.2f", amount)}", Toast.LENGTH_LONG).show()

            // Dismiss the dialog
            dialog.dismiss()
        }

        dialog.show()
    }
    }
