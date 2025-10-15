package com.example.expensetracker

// This class definition is inferred from the missing 'type' and 'date' parameters
data class Transaction(
    val id: Int,
    val title: String,
    val amount: Double,
    // These were the missing parameters, confirming their existence:
    val type: String,
    val date: String
)