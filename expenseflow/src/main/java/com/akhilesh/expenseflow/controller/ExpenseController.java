package com.akhilesh.expenseflow.controller;

import com.akhilesh.expenseflow.dto.ExpenseRequestDTO;
import com.akhilesh.expenseflow.entity.Expense;
import com.akhilesh.expenseflow.entity.User;
import com.akhilesh.expenseflow.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<Expense> createExpense(
            @Valid @RequestBody ExpenseRequestDTO request,
            @AuthenticationPrincipal User user) {

        Expense expense =
                expenseService.createExpense(request, user);

        return ResponseEntity.ok(expense);
    }

    @GetMapping
    public ResponseEntity<List<Expense>> getExpenses(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                expenseService.getUserExpenses(user)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequestDTO request,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                expenseService.updateExpense(id, request, user)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(
            @PathVariable Long id,
            @AuthenticationPrincipal User user) {

        expenseService.deleteExpense(id, user);

        return ResponseEntity.ok("Expense deleted successfully");
    }
}