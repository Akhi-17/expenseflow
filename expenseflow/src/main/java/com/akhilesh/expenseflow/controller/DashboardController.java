package com.akhilesh.expenseflow.controller;

import com.akhilesh.expenseflow.dto.CategoryExpenseSummaryDTO;
import com.akhilesh.expenseflow.dto.DashboardResponseDTO;
import com.akhilesh.expenseflow.dto.MonthlyExpenseSummaryDTO;
import com.akhilesh.expenseflow.entity.User;
import com.akhilesh.expenseflow.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final ExpenseService expenseService;

    @GetMapping("/total")
    public ResponseEntity<Map<String, Double>> getTotalExpenses(
            @AuthenticationPrincipal User user) {

        Double total = expenseService.getTotalExpenses(user);

        return ResponseEntity.ok(
                Map.of("totalExpenses", total)
        );
    }

    @GetMapping("/category")
    public ResponseEntity<List<CategoryExpenseSummaryDTO>> getExpensesByCategory(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                expenseService.getExpensesByCategory(user)
        );
    }


    @GetMapping("/monthly")
    public ResponseEntity<List<MonthlyExpenseSummaryDTO>> getMonthlyExpenses(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                expenseService.getMonthlyExpenses(user)
        );
    }

    @GetMapping
    public ResponseEntity<DashboardResponseDTO> getDashboard(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                expenseService.getDashboard(user)
        );
    }
}