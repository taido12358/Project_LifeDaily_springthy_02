package com.taido.lifedaily.Service.Admin;

import com.taido.lifedaily.Model.Role;
import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Repository.RoleRepository;
import com.taido.lifedaily.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public List<User> filterByUsernameAndRole(String username, String Role){
        if(username.isEmpty()) username = null;
        if(Role.isEmpty()) Role = null;
        return userRepository.findUserByUsernameContainingAndRole(username, roleRepository.findByRoleName(Role));
    }

    public User getUserById(Integer id){
        return userRepository.findById(id).orElse(null);
    }

    // role
    public List<Role> getAllRoles(){
        return roleRepository.findAll();
    }

    public Role getRoleById(Integer id){
        return roleRepository.findById(id).orElse(null);
    }

    public User save(User user){
        return userRepository.save(user);
    }

    public void delete(User user){
        userRepository.delete(user);
    }


    public int coutUserByRole(Integer role){
        return (int) userRepository.countUserByRole(roleRepository.findById(role).orElse(null));
    }
}
