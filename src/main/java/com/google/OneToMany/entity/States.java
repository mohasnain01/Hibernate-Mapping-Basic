package com.google.OneToMany.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class States {
    @Id
    private int id;
    private String name;
    private long population;
    private String capital;
    private long budget;
}
