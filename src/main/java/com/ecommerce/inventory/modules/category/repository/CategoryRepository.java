package com.ecommerce.inventory.modules.category.repository;

import com.ecommerce.inventory.modules.category.model.Category;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/**
 * @author {ANAS}
 **/
@Repository
public interface CategoryRepository extends CrudRepository<Category,Long> {
}
