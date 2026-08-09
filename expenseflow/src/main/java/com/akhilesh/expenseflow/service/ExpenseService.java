package com.akhilesh.expenseflow.service;

import com.akhilesh.expenseflow.dto.ExpenseRequestDTO;
import com.akhilesh.expenseflow.entity.Expense;
import com.akhilesh.expenseflow.entity.User;
import com.akhilesh.expenseflow.exception.ExpenseNotFoundException;
import com.akhilesh.expenseflow.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public Expense createExpense(
            ExpenseRequestDTO request,
            User user) {

        Expense expense = new Expense();

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());
        expense.setUser(user);

        return expenseRepository.save(expense);
    }

    public List<Expense> getUserExpenses(User user) {

        return expenseRepository.findByUserId(user.getId());
    }
    public Expense updateExpense(
            Long expenseId,
            ExpenseRequestDTO request,
            User user) {

        Expense expense = expenseRepository
                .findById(expenseId)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found"));

        if (!expense.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot update this expense");
        }

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());

        return expenseRepository.save(expense);
    }

    public void deleteExpense(Long expenseId, User user) {

        Expense expense = expenseRepository
                .findById(expenseId)
                .orElseThrow(() ->
                        new ExpenseNotFoundException("Expense not found"));

        if (!expense.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot delete this expense");
        }

        expenseRepository.delete(expense);
    }
}