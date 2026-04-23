package com.example.Tourist.Modal;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tourist{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    private String name;

    @NotBlank
    private String email;

    private Integer age;
    
    private String phone;
  
    private String gender;
  
    private String nationality;
   
    private String destination;
 
    private Integer numberOfDays;
   
    private Integer budget;
    
    private String preferredFood;
}
