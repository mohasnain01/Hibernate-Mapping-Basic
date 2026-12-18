package com.google.OneToOne.controller;

import com.google.OneToOne.dao.PersonPanDao;
import com.google.OneToOne.entity.Pan;
import com.google.OneToOne.entity.Person;

public class GetPanAndPersonNumber {

    static void main() {
        PersonPanDao dao = new PersonPanDao();

        Pan pan = dao.getPersonAndPanByPanNumber("58FTR75H");

        System.out.println(pan);

        Person person = pan.getPerson();

        System.out.println(person.getName());
    }
}
