package com.attraction.session20_bai02.repository;

import com.attraction.session20_bai02.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository
        extends JpaRepository<Role, Long> {
}