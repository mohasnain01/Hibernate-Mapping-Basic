package com.google.OneToOne.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@Entity
@Table(name = "pan")
public class Pan {
    @Id
    @Column(name = "pannumber")
    private String panNumber;
    private LocalDate dob;
    @CreationTimestamp
    private LocalDateTime doi;
    @OneToOne(mappedBy = "pan")
    private Person person;
}
