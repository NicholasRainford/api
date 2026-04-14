package com.questboardacademy.api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "quests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Quest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    @Column(name = "client_name")
    private String clientName;

    @NotBlank
    private String city;

    @NotNull
    @Min(0)
    private Integer reward;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Difficulty difficulty;

    @NotNull
    @Enumerated(EnumType.STRING)
    private QuestStatus status;

    @NotNull
    private Boolean urgent;

    @NotBlank
    @Column(length = 2000)
    private String description;
}