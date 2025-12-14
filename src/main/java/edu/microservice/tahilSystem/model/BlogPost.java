package edu.microservice.tahilSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class BlogPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 5000)
    private String content;

    // Yeni Eklenen Alanlar
    private String firstName; // Ad
    private String lastName;  // Soyad
    private String email;     // Mail Adresi
    private String gender;    // Cinsiyet

    private LocalDate publishDate;
    private String imagePath;
    
    @Column(length = 500)
    private String summary;
}
