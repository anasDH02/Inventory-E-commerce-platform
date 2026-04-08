package com.ecommerce.inventory.modules.order.repository;

import com.ecommerce.inventory.modules.order.model.Order;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author {USER}
 **/

@Repository
public interface OrderRepository extends CrudRepository<Order,Long> {
    Optional<Order> getByUserId(Long id);

}
