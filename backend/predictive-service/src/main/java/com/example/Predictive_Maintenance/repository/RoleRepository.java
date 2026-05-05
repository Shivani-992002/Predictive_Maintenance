package com.example.Predictive_Maintenance.repository;

import com.example.Predictive_Maintenance.model.ERole;
import com.example.Predictive_Maintenance.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
  Optional<Role> findByName(ERole name);
}
