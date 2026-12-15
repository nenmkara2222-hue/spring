package kh.edu.istad.ecommerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "e1_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User{
        @Id
       private UUID id;
        @Column(nullable = false, unique = true, length = 28)
        private String username;
        @Column(nullable = false)
        private  String password;
        @Column(nullable = false, length = 36)
        private  String fullName;


        @OneToOne(mappedBy = "user")
        private Customer customer;
}
