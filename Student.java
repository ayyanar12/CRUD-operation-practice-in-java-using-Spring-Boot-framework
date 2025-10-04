package com.example.lombokProblem.Model;

import lombok.*;
import org.springframework.stereotype.Component;

@Component
@Setter
@Data
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    private int rollno;
    private String name;
    private String technology;
}
