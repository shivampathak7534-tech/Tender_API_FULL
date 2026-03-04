package com.example.tendermanagementNew.repository;

import com.example.tendermanagementNew.models.RoleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<RoleModel , Integer> {
}
