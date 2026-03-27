package com.sahil.finance_plus.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sahil.finance_plus.entity.Expense;
import com.sahil.finance_plus.repository.ExpenseRepository;
import com.sahil.finance_plus.service.ExpenseService;
import com.sahil.finance_plus.service.GeminiService;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*") // Allows your frontend to talk to this backend
public class ExpenseController {
	
	@Autowired
    private ExpenseService expenseService;
    
    @Autowired
    private GeminiService geminiService;

    @GetMapping("/advice")
    public String getAdvice() {
        List<Expense> expenses = expenseService.getAllExpenses();
        
        StringBuilder summary = new StringBuilder("Analyze my expenses: ");
        for (Expense e : expenses) {
            summary.append(e.getTitle()).append(" (").append(e.getAmount()).append("), ");
        }
        summary.append("Give me one short tip to save money.");

        String rawResponse = geminiService.getFinancialAdvice(summary.toString());
        
        // Quick trick to extract just the text from the Gemini JSON
        try {
            int start = rawResponse.indexOf("\"text\": \"") + 9;
            int end = rawResponse.indexOf("\"", start);
            return rawResponse.substring(start, end).replace("\\n", "\n").replace("\\*", "");
        } catch (Exception e) {
            return "AI is thinking... Try adding more expenses first!";
        }
    }
    

    @GetMapping
    public List<Expense> getAll() {
        return expenseService.getAllExpenses();
    }

    @PostMapping
    public Expense add(@RequestBody Expense expense) {
        return expenseService.saveExpense(expense);
    }
    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return "Expense with ID " + id + " deleted successfully!";
    }
}