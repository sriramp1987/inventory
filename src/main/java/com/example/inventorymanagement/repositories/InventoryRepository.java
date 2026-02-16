package com.example.inventorymanagement.repositories;

import com.example.inventorymanagement.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    /*@Query("""
            UPDATE Inventory i SET i.stock = :quantity WHERE i.productId = :pid """)
    int increaseStock(@Param("pid") Long id,@Param("quantity") int quantity);*/

}
