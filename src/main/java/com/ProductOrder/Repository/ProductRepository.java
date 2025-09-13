package com.ProductOrder.Repository;

import org.springframework.data.repository.CrudRepository;
import com.ProductOrder.Model_Entity.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {
}
