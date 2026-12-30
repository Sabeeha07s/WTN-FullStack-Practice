package com.talentnext.app;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
 @Entity public class Course { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @NotBlank public String title; @NotBlank public String department; }