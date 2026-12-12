package com.example.Inventory_Reservation_API.repository;

import com.example.Inventory_Reservation_API.entity.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository  extends JpaRepository<Product,Long> {
    boolean existsBySku(String sku);
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("""
        select  p from product p
        where p.id=:id
        """)
    Optional<Product> findByIdWithLock(@Param("id") Long id);
}
