package com.akhilesh.expenseflow.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class DashboardResponseDTO {

    private Double totalExpenses;

    private List<CategoryExpenseSummaryDTO> categorySummary;

    private List<MonthlyExpenseSummaryDTO> monthlySummary;
}