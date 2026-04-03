package com.taido.lifedaily.Service.User.health;

import com.taido.lifedaily.Model.BodyWeight;
import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Repository.BodyWeightRepository;
import com.taido.lifedaily.Repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BodyWeightService {

    private final BodyWeightRepository bodyWeightRepository;
    private final UserRepository userRepository;

    public BodyWeightService(BodyWeightRepository bodyWeightRepository, UserRepository userRepository) {
        this.bodyWeightRepository = bodyWeightRepository;
        this.userRepository = userRepository;
    }

    public BodyWeight getBodyWeightByUserIdAndNearestDate(String username){
        List<BodyWeight> results = bodyWeightRepository.findLatestByUserId(userRepository.findUserByUsername(username).getId(), PageRequest.of(0, 1));
        if (!results.isEmpty()) {
            return results.get(0);
        } else {
            return null;
        }
    }

    public User getUserByUsername(String username){
        return userRepository.findUserByUsername(username);
    }

    public void save(BodyWeight bodyWeight){
        bodyWeightRepository.save(bodyWeight);
    }
}
