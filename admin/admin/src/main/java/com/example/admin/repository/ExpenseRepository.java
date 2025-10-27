
package com.example.admin.repository;

import com.example.admin.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    long countBy();
    @Query("select coalesce(sum(e.amount),0) from Expense e")
    BigDecimal sumAllAmounts();
}
