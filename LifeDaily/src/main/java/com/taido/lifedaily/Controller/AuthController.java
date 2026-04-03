package com.taido.lifedaily.Controller;

import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Repository.UserRepository;
import com.taido.lifedaily.Service.AccountService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.Instant;

@Controller
public class AuthController {
    private final PasswordEncoder passwordEncoder;
    private final AccountService accountService;
    private final UserRepository userRepository;

    public AuthController(PasswordEncoder passwordEncoder, AccountService accountService, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.accountService = accountService;
        this.userRepository = userRepository;
    }

    @GetMapping({"/login", ""})
    public String redirectLogin(){
        return "login";
    }

    @GetMapping("/register")
    public String redirectRegister(Model model, @RequestParam(required = false) String error){
        model.addAttribute("user", new User());
        model.addAttribute("error", error);
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("user") User user,
                           @RequestParam("confirmPassword") String confirmPassword){

        if(accountService.getUserByUsername(user.getUsername()) != null){
            return "redirect:/register?error=usernameExistError";
        }else if(accountService.getUserByEmail(user.getEmail()) != null){
            return "redirect:/register?error=emailExistError";
        }else if(user.getPasswordHash().length() < 6){
            return "redirect:/register?error=passwordLengthError";
        }

        if(user.getPasswordHash().equals(confirmPassword)){
            user.setRole(accountService.getRoleById(1));
            user.setCreatedAt(Instant.now());
            user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
            accountService.save(user);
            return "redirect:/login";
        }else {
            return "redirect:/register?error=passwordConfirmError";
        }
    }

    @GetMapping("/forgot-password")
    public String redirectForgotPassword(){
        return "forgot-password";
    }

    @GetMapping("/home")
    public String redirectHome(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String role = userRepository.findUserByUsername((authentication.getName())).getRole().getRoleName();
        if(role.equals("user")){
            return "redirect:/user";
        }else if(role.equals("admin")){
            return "redirect:/admin";
        }
//        else if(role.equals("ROLE_MANAGER")){
//
//        }

        return "/login";
    }
}
