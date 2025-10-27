
package com.example.employee.repository;

import com.example.employee.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    long countByClientId(Long clientId);

    @Query("select coalesce(sum(i.amount), 0) from Invoice i where i.clientId = :clientId")
    BigDecimal sumAmountByClientId(@Param("clientId") Long clientId);

    @Query("select coalesce(sum(i.amount), 0) from Invoice i where i.clientId = :clientId and i.paid = :paid")
    BigDecimal sumAmountByClientIdAndPaid(@Param("clientId") Long clientId, @Param("paid") boolean paid);
}
