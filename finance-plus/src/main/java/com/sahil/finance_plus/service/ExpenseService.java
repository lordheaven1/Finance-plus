package com.sahil.finance_plus.service;

import com.sahil.finance_plus.entity.Expense;
import com.sahil.finance_plus.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;
    
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    // This method gets all data from MySQL
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // This method saves new data
    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }
}