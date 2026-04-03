package com.taido.lifedaily.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "reminders")
public class Reminder {
    @Id
    @Column(name = "reminder_id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "title", length = 100)
    private String title;

    @Lob
    @Column(name = "message")
    private String message;

    @Column(name = "reminder_time")
    private Instant reminderTime;

    @ColumnDefault("'none'")
    @Lob
    @Column(name = "repeat_interval")
    private String repeatInterval;

}