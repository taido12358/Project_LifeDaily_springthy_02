package com.taido.lifedaily.Controller.Admin;

import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Service.Admin.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@Controller
@RequestMapping("/admin/users")
public class ManagerUser {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public ManagerUser(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("")
    public String redirectUsers(Model model){
        model.addAttribute("users", userService.getAll());
        model.addAttribute("roles", userService.getAllRoles());

        return "admin/user/manager-user";
    }

    @GetMapping("/filter")
    public String redirectFilter(Model model,
                                 @RequestParam("FindByUsername") String username,
                                 @RequestParam("role") String role){
        model.addAttribute("users", userService.filterByUsernameAndRole(username, role));
        model.addAttribute("FindByUsername", username);
        model.addAttribute("FindByrole", role);
        model.addAttribute("roles", userService.getAllRoles());
        return "admin/user/manager-user";
    }

    @GetMapping("/addUser")
    public String redirectAddUser(Model model){
        model.addAttribute("user", new com.taido.lifedaily.Model.User());
        model.addAttribute("roles", userService.getAllRoles());
        return "admin/user/form-user";
    }

    @PostMapping("/addUser")
    public String addUser(@ModelAttribute("user") User user){
        if (user.getId() != null) {
            // Update
            User existingUser = userService.getUserById(user.getId());

            existingUser.setUsername(user.getUsername());
            existingUser.setEmail(user.getEmail());
            existingUser.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
            existingUser.setRole(userService.getRoleById(user.getRole().getId()));

            userService.save(existingUser);
        } else {
            // Create
            user.setRole(userService.getRoleById(user.getRole().getId()));
            if(user.getCreatedAt() == null){
                user.setCreatedAt(Instant.now());
            }
            user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));

            userService.save(user);
        }

        return "redirect:/admin/users";
    }

    @GetMapping("/edit/{id}")
    public String redirectEditUser(@PathVariable("id") Integer id, Model model){
        model.addAttribute("user", userService.getUserById(id));
        model.addAttribute("roles", userService.getAllRoles());
        return "admin/user/form-user";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") Integer id) {
        userService.delete(userService.getUserById(id));
        return "redirect:/admin/users";
    }

}
