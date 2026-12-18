package com.google.OneToOne.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
@ToString(exclude = {"pan", "email"})
public class Person {
    @Id
    private int id;
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @OneToOne
    @JoinColumn(name = "pannumber")
    private Pan pan;
}
