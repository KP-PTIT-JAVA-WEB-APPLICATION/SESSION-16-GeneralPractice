package com.ptit.ecommerce.repository;

import com.ptit.ecommerce.model.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
