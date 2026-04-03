package org.example.demospringsecurity.repository;

import org.example.demospringsecurity.entity.ERole;
import org.example.demospringsecurity.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    Optional<Role> findByName(ERole name);
}
