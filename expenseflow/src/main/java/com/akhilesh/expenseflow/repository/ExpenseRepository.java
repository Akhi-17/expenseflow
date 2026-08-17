package com.akhilesh.expenseflow.repository;

import com.akhilesh.expenseflow.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUserId(Long userId);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.user.id = :userId")
    Double getTotalExpenses(@Param("userId") Long userId);

    @Query("""
       SELECT e.category.name, COALESCE(SUM(e.amount), 0)
       FROM Expense e
       WHERE e.user.id = :userId
       GROUP BY e.category.name
       """)
    List<Object[]> getExpensesByCategory(@Param("userId") Long userId);

    @Query("""
       SELECT FUNCTION('MONTH', e.createdAt),
              FUNCTION('YEAR', e.createdAt),
              COALESCE(SUM(e.amount), 0)
       FROM Expense e
       WHERE e.user.id = :userId
       GROUP BY FUNCTION('YEAR', e.createdAt),
                FUNCTION('MONTH', e.createdAt)
       ORDER BY FUNCTION('YEAR', e.createdAt),
                FUNCTION('MONTH', e.createdAt)
       """)
    List<Object[]> getMonthlyExpenses(@Param("userId") Long userId);
}