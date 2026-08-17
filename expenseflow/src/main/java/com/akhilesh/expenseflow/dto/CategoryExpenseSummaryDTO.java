package com.akhilesh.expenseflow.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CategoryExpenseSummaryDTO {

    private String category;
    private Double totalAmount;
}