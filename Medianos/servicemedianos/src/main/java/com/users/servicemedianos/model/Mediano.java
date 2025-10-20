package com.users.servicemedianos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "medianos")
@Data
@Table
@NoArgsConstructor
@AllArgsConstructor
public class Mediano {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(unique=true)
    private String name;

    private long height;

    private String email;
}
