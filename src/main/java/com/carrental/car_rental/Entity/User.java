package com.carrental.car_rental.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data                   
@Builder               
@NoArgsConstructor 
@AllArgsConstructor     
public class User 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
 
    @Column(nullable = false, length = 100)
    private String name;
 
    @Column(nullable = false, unique = true, length = 150)
    private String email;
 
    @Column(nullable = false)
    private String password; // bcrypt hash
 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;
 
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
 
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
 
    public enum Role 
    {
        CUSTOMER,
        AGENCY
    }   
}
