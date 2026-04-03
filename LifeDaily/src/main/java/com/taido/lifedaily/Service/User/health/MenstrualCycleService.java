package com.taido.lifedaily.Service.User.health;

import com.taido.lifedaily.Model.MenstrualCycle;
import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.taido.lifedaily.Repository.MenstrualCycleRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class MenstrualCycleService {
    private final MenstrualCycleRepository mergencyCycleRepoitory;
    private final UserRepository userRepository;

    public MenstrualCycleService(MenstrualCycleRepository mergencyCycleRepoitory, UserRepository userRepository) {
        this.mergencyCycleRepoitory = mergencyCycleRepoitory;
        this.userRepository = userRepository;
    }

    public void save(MenstrualCycle menstrualCycle){
        mergencyCycleRepoitory.save(menstrualCycle);
    }

    public MenstrualCycle getMenstrualCycleByUserIdAndNearestDate(String username){
        Pageable pageable = PageRequest.of(0, 1);
        List<MenstrualCycle> results =  mergencyCycleRepoitory.findLatestByUserIdAndEndDate(username, pageable);
        if (!results.isEmpty()) {
            return results.get(0);
        } else {
            return null;
        }
    }

    public User getUserByUsername(String username){
        return userRepository.findUserByUsername(username);
    }

    private long getDayBetween(LocalDate daystart, LocalDate dayend){
        return (dayend.toEpochDay() - daystart.toEpochDay()) + 1;
    }

    public long getDayBetween(MenstrualCycle menstrualCycle){
        return getDayBetween(menstrualCycle.getStartDate(), menstrualCycle.getEndDate());
    }

    public long getDayByMenstrualCycle(String username){
        MenstrualCycle menstrualCycle = getMenstrualCycleByUserIdAndNearestDate(username);
        LocalDate now = LocalDate.now();
        LocalDate endDate = menstrualCycle.getEndDate();
        LocalDate startDate = menstrualCycle.getStartDate();
        if(now.isAfter(startDate) && now.isBefore(endDate) || now.isEqual(startDate)){
            return getDayBetween(startDate, now);
        }else if(now.isEqual(endDate)){
            return -1;
        }

        return 0;
    }
}
