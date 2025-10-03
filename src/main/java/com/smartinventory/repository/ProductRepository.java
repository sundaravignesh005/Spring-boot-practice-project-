package com.smartinventory.repository;

import com.smartinventory.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    // Must match the field name in Product: "quantity"
    List<Product> findByQuantityLessThanEqual(int threshold);
}
