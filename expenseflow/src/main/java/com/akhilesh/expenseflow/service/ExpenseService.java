package com.akhilesh.expenseflow.service;

import com.akhilesh.expenseflow.dto.ExpenseRequestDTO;
import com.akhilesh.expenseflow.dto.ExpenseResponseDTO;
import com.akhilesh.expenseflow.entity.Category;
import com.akhilesh.expenseflow.entity.Expense;
import com.akhilesh.expenseflow.entity.User;
import com.akhilesh.expenseflow.exception.ExpenseNotFoundException;
import com.akhilesh.expenseflow.repository.CategoryRepository;
import com.akhilesh.expenseflow.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseResponseDTO createExpense(
            ExpenseRequestDTO request,
            User user) {

        Expense expense = new Expense();

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        Category category = categoryRepository
                .findById(request.getCategoryId())
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));

        expense.setCategory(category);
        expense.setDescription(request.getDescription());
        expense.setUser(user);

        Expense savedExpense = expenseRepository.save(expense);

        return convertToResponse(savedExpense);
    }

    public List<ExpenseResponseDTO> getUserExpenses(User user) {

        return expenseRepository.findByUserId(user.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public ExpenseResponseDTO updateExpense(
            Long expenseId,
            ExpenseRequestDTO request,
            User user) {

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() ->
                        new ExpenseNotFoundException(
                                "Expense not found"));

        if (!expense.getUser().getId().equals(user.getId())) {
            throw new RuntimeException(
                    "You cannot update this expense");
        }

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        Category category = categoryRepository
                .findById(request.getCategoryId())
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));

        expense.setCategory(category);
        expense.setDescription(request.getDescription());

        Expense updatedExpense =
                expenseRepository.save(expense);

        return convertToResponse(updatedExpense);
    }

    public void deleteExpense(
            Long expenseId,
            User user) {

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() ->
                        new ExpenseNotFoundException(
                                "Expense not found"));

        if (!expense.getUser().getId().equals(user.getId())) {
            throw new RuntimeException(
                    "You cannot delete this expense");
        }

        expenseRepository.delete(expense);
    }

    private ExpenseResponseDTO convertToResponse(
            Expense expense) {

        return new ExpenseResponseDTO(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory().getName(),
                expense.getDescription(),
                expense.getCreatedAt(),
                expense.getUpdatedAt()
        );
    }
}