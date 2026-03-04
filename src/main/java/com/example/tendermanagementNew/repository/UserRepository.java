package com.example.tendermanagementNew.repository;

import com.example.tendermanagementNew.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserModel , Integer> {
    UserModel findByEmail(String email);
}
