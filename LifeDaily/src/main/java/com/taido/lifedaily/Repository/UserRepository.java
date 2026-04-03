package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.Role;
import com.taido.lifedaily.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.management.relation.Relation;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    @Query("SELECT u FROM User u WHERE (:username IS NULL OR u.username LIKE %?1%)" +
            " AND (:role IS NULL OR u.role = :role)\n")
    List<User> findUserByUsernameContainingAndRole(String username, Role role);

    long countUserByRole(Role role);

    @Query("SELECT u FROM User u JOIN FETCH u.role WHERE u.username = :username")
    User findUserByUsername(@Param("username") String username);

    User findUserByEmail(String email);
}
