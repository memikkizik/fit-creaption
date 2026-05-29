package com.fitcreaption;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

// JpaRepository -> MongoRepository oldu. Long -> String oldu.
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
}