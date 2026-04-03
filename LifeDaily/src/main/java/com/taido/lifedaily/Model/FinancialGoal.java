package com.taido.lifedaily.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "financial_goals")
public class FinancialGoal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "goal_id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "target_amount", precision = 15, scale = 2)
    private BigDecimal targetAmount;

    @ColumnDefault("0.00")
    @Column(name = "current_amount", precision = 15, scale = 2)
    private BigDecimal currentAmount;

    @Column(name = "target_date")
    private LocalDate targetDate;

    public double getProgress() {
        double progress = 0.0;
        if (targetAmount != null && targetAmount.compareTo(BigDecimal.ZERO) > 0) {
            progress = currentAmount
                    .divide(targetAmount, 4, RoundingMode.HALF_UP) // chia lấy 4 số thập phân
                    .multiply(BigDecimal.valueOf(100))
                    .doubleValue();
        }
        return Math.min(progress, 100);
    }
}