package com.google.OneToMany.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.Set;
@Data
@Entity
public class Country {
    @Id
    private int id;
    private String name;
    private int noOfStates;
    private String capital;
    @OneToMany(cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private Set<States> states;

}
