package com.taido.lifedaily.Service.User.calorie;

import com.taido.lifedaily.DTO.User.Calorie.FoodDTO;
import com.taido.lifedaily.DTO.User.Calorie.MealCateDTO;
import com.taido.lifedaily.DTO.User.Calorie.TotalCaloTodayDTO;
import com.taido.lifedaily.Model.Food;
import com.taido.lifedaily.Model.MealCategory;
import com.taido.lifedaily.Model.User;
import com.taido.lifedaily.Model.UserMeal;
import com.taido.lifedaily.Repository.FoodRepository;
import com.taido.lifedaily.Repository.MealCategoryRepository;
import com.taido.lifedaily.Repository.UserMealRepository;
import com.taido.lifedaily.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserMealService {
    private final UserMealRepository userMealRepository;
    private final UserRepository userRepository;
    private final FoodRepository foodRepository;
    private final MealCategoryRepository mealCategoryRepository;

    public UserMealService(UserMealRepository userMealRepository, UserRepository userRepository, FoodRepository foodRepository, MealCategoryRepository mealCategoryRepository) {
        this.userMealRepository = userMealRepository;
        this.userRepository = userRepository;
        this.foodRepository = foodRepository;
        this.mealCategoryRepository = mealCategoryRepository;
    }

    public List<UserMeal> getUserMealByUserId(Integer userId){
        return userMealRepository.findUserMealByUser(userRepository.findById(userId).orElse(null));
    }

    public List<UserMeal> getUserMealByUsernameOfTheDay(String username){
        return userMealRepository.findUserMealByUserAndDate(userRepository.findUserByUsername(username), java.time.LocalDate.now());
    }

    public List<UserMeal> getUserMealByUsernameOfTheDay(String username, LocalDate date){
        return userMealRepository.findUserMealByUserAndDate(userRepository.findUserByUsername(username), date);
    }

    public void save(UserMeal userMeal){
        userMealRepository.save(userMeal);
    }

    // #set View list UserMeal
    public TotalCaloTodayDTO getMealOfTheDayDTOByUsername(String username) {
        TotalCaloTodayDTO dto = new TotalCaloTodayDTO();
        List<MealCateDTO> listMealCateDto = new ArrayList<>();

        List<UserMeal> userMeals = getUserMealByUsernameOfTheDay(username);

        Set<MealCategory> mealCategories = userMeals.stream()
                .map(UserMeal::getMealCategory)
                .collect(Collectors.toSet());

        for (MealCategory mealCategory : mealCategories) {
            MealCateDTO mealCateDTO = new MealCateDTO();
            mealCateDTO.setId(mealCategory.getId());
            mealCateDTO.setName(mealCategory.getName());

            // Lọc ra tất cả các món thuộc category này
            List<FoodDTO> foods = userMeals.stream()
                    .filter(um -> um.getMealCategory().equals(mealCategory))
                    .map(userMeal -> {
                        FoodDTO foodDTO = new FoodDTO();
                        foodDTO.setId(userMeal.getFood().getId());
                        foodDTO.setName(userMeal.getFood().getName());
                        foodDTO.setGrams(userMeal.getAmountGrams());
                        foodDTO.setCalorie(Math.round(
                                (float) userMeal.getAmountGrams() *
                                        ((float) userMeal.getFood().getCaloriesPer100g() / 100)
                        ));
                        return foodDTO;
                    })
                    .collect(Collectors.toList());

            mealCateDTO.setFoods(foods);
            listMealCateDto.add(mealCateDTO);
        }

        dto.setMealCateDTOList(listMealCateDto);
        return dto;
    }


    // food
    public List<Food> getAllFood(){
        return foodRepository.findAll();
    }
    public Food getFoodById(Integer id){
        return foodRepository.findById(id).orElse(null);
    }

    // meal-cate
    public List<MealCategory> getAllMealCategory(){
        return mealCategoryRepository.findAll();
    }
    public MealCategory getMealCategoryById(Integer id){
        return mealCategoryRepository.findById(id).orElse(null);
    }

    // total
    // @calorie
    public double getTotalCaloriesByUsername(String username){
        List<UserMeal> userMeals = getUserMealByUsernameOfTheDay(username);
        double totalCalories = 0;
        for(UserMeal userMeal : userMeals){
            totalCalories += (double) userMeal.getFood().getCaloriesPer100g() * ((double) userMeal.getAmountGrams() / 100);
        }
        return totalCalories;
    }

    // @calorie - set different calo > userWorkout
    public double getTotalCaloriesByUsername(String username, LocalDate date){
        List<UserMeal> userMeals = getUserMealByUsernameOfTheDay(username, date);
        double totalCalories = 0;
        for(UserMeal userMeal : userMeals){
            totalCalories += (double) userMeal.getFood().getCaloriesPer100g() * ((double) userMeal.getAmountGrams() / 100);
        }
        return totalCalories;
    }

    // user
    public User getUserByUserName(String username){
        return userRepository.findUserByUsername(username);
    }
}
