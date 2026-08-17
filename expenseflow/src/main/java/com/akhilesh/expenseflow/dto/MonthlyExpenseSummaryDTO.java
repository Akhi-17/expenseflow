package com.akhilesh.expenseflow.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MonthlyExpenseSummaryDTO {

    private Integer month;
    private Integer year;
    private Double totalAmount;
}