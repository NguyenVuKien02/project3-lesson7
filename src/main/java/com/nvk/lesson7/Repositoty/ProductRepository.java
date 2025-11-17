package com.nvk.lesson7.Repositoty;

import com.nvk.lesson7.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ProductRepository extends
        JpaRepository<Product, Long> {
}