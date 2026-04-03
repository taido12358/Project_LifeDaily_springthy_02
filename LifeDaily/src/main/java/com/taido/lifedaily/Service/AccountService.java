package com.taido.lifedaily.Service;

import com.taido.lifedaily.Model.Role;
import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Repository.RoleRepository;
import com.taido.lifedaily.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public AccountService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }
    public Role getRoleById(Integer id){
        return roleRepository.findById(id).orElse(null);
    }

    public User save(User user){
        return userRepository.save(user);
    }

    public User getUserByUsername(String username){
        return userRepository.findUserByUsername(username);
    }

    public User getUserByEmail(String email){
        return userRepository.findUserByEmail(email);
    }
}
