package edu.microservice.tahilSystem.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BlogPostDTO {
    private Long id;
    private String title;
    private String content;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private LocalDate publishDate;
    private String imagePath;
    private String summary;
}
