package com.smartshop.smartshopcafteria.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "User")
@Data

public class User {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @NotNull(message = "The user name must be flled")
 @Column(unique = false,nullable = false)
 private String username;

 @NotNull(message = "Please fill the Your Email")
 @Column(unique = true,nullable = true)
 private String email;

 @NotNull(message = "Please fill your Phone number")
 @Column(unique = false,nullable = false)
 private String Phonenumber;

 @NotNull(message = "please fill your password")
 @Column(unique = false,nullable = false)
 @Size(min = 6,message = "please set the password that is not bellow 6 digits")
 private String Password;

 @NotNull(message = "Please select your Role Please")
 @Enumerated(EnumType.STRING)
 @Column(nullable = false)
 private Role role;

    public void setRole(String value) {

    }
 public void setRole(@NotNull(message = "Please select your Role Please") Role role) {
 }

 public enum Role{
  Parent,
  Shopkeeper
 }
 @OneToMany(mappedBy = "parent" ,cascade = CascadeType.ALL)
 private List<Students> students;
}
