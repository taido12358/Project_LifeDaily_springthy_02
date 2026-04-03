package com.taido.lifedaily.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "user_meals")
public class UserMeal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_id")
    private Food food;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "amount_grams")
    private Integer amountGrams;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "meal_category_id")
    private MealCategory mealCategory;

}