package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  RoleRepository extends JpaRepository<Role, Integer> {

    Role findByRoleName(String roleName);
}
