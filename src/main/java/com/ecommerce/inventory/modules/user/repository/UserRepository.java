package com.ecommerce.inventory.modules.user.repository;

import com.ecommerce.inventory.modules.user.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author {USER}
 **/

@Repository
public interface UserRepository extends CrudRepository<User,Long> {

    Optional<User> findByEmail(String email);
}
