package com.taido.lifedaily.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "daily_calories")
public class DailyCalory {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "date")
    private LocalDate date;

    @ColumnDefault("0")
    @Column(name = "total_calories_in")
    private Integer totalCaloriesIn;

    @ColumnDefault("0")
    @Column(name = "total_calories_out")
    private Integer totalCaloriesOut;

    @Column(name = "net_calories")
    private Integer netCalories;

}