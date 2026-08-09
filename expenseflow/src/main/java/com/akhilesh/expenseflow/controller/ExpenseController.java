package com.akhilesh.expenseflow.controller;

import com.akhilesh.expenseflow.dto.ExpenseRequestDTO;
import com.akhilesh.expenseflow.dto.ExpenseResponseDTO;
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
    public ResponseEntity<ExpenseResponseDTO> createExpense(
            @Valid @RequestBody ExpenseRequestDTO request,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                expenseService.createExpense(request, user)
        );
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getExpenses(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                expenseService.getUserExpenses(user)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense(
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

        return ResponseEntity.ok(
                "Expense deleted successfully"
        );
    }
}