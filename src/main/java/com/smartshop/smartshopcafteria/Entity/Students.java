package com.smartshop.smartshopcafteria.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Students {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Student name not filled")
    @Column(unique = false, nullable = false)
    private String studentName;

    @Column(unique = false, nullable = true)
    private String registrationNumber;

    @NotBlank(message = "Please fill your student currently class")
    @Column(unique = false, nullable = false)
    private String studentClass;

    @NotNull(message = "please fill your Student balance")
    @Column( nullable = false)
    private Double studentBalance;


   @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
   private List<Transaction> transactions;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", nullable = false)
    private User parent;
}
