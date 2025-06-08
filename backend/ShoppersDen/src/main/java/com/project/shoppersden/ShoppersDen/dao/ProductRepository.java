package com.project.shoppersden.ShoppersDen.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.shoppersden.ShoppersDen.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
