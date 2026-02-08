package com.example.as4.model.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KarateGroupDTO {
    private Long id;
    private String groupName;
    private String days;
    private String lessonTime;
    private Integer students;
    private String sempaiName;
    private Integer maxStudents;
}
