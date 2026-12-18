package com.google.OneToOne.controller;

import com.google.OneToOne.dao.PersonPanDao;
import com.google.OneToOne.entity.Pan;
import com.google.OneToOne.entity.Person;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class InsertPersonPan {

    static void main() {
        PersonPanDao dao = new PersonPanDao();
        Pan pan = new Pan();
        pan.setPanNumber("58FTR75H");
        pan.setDob(LocalDate.parse("2005-01-06"));

        Person person = new Person();
        person.setId(989878);
        person.setName("Mohasnain");
        person.setEmail("mohasnain@121");

        dao.savePersonPan(person, pan);
    }
}
