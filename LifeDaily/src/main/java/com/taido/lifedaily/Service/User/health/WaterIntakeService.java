package com.taido.lifedaily.Service.User.health;

import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Model.WaterIntake;
import com.taido.lifedaily.Repository.UserRepository;
import com.taido.lifedaily.Repository.WaterIntakeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WaterIntakeService {
    private final WaterIntakeRepository waterIntakeRepository;
    private final UserRepository userRepository;

    public WaterIntakeService(WaterIntakeRepository waterIntakeRepository, UserRepository userRepository) {
        this.waterIntakeRepository = waterIntakeRepository;
        this.userRepository = userRepository;
    }

    public List<WaterIntake> getAllWaterIntake(){
        return waterIntakeRepository.findAll();
    }

    public List<WaterIntake> getWaterIntakeByUsername(String username){
        return waterIntakeRepository.findWaterIntakeByUser(userRepository.findUserByUsername(username));
    }

    public WaterIntake getWaterIntakeToday(String username){
        LocalDate today = LocalDate.now();
        return waterIntakeRepository.findWaterIntakesByDateAndUsername(today, username);
    }

    public User getUserByUsername(String username){
        return userRepository.findUserByUsername(username);
    }


    public void save(WaterIntake waterIntake){
        waterIntakeRepository.save(waterIntake);
    }
}
