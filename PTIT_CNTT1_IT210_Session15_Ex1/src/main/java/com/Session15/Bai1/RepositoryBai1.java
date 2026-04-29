package com.Session15.Bai1;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;



@Repository
public interface RepositoryBai1 extends JpaRepository<Product,Long> {

    /**
     * Giải quyết 2 lỗi:
     * 1. PriceLessThanEqual: Để lấy giá <= maxPrice
     * 2. StockQuantityGreaterThan: Để đảm bảo tồn kho > 0
     */
    @Query("SELECT p FROM Product p WHERE p.category = ?1 AND p.price <= ?2 AND p.stockQuantity > 0")
    List<Product> findProductsByBusinessRules(String category, Double maxPrice);
}
