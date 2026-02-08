package com.example.as4.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "karategroups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KarateGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String groupName;
    @Column(nullable = false)
    private String days;
    @Column(nullable = false)
    private String lessonTime;
    @Column(nullable = false)
    private Integer students;
    @Column(nullable = false)
    private String sempaiName;
    @Column(nullable = false)
    private Integer maxStudents;

}
