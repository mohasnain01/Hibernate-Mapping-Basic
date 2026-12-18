package com.google.OneToOne.controller;

import com.google.OneToOne.dao.PersonPanDao;
import com.google.OneToOne.entity.Pan;
import com.google.OneToOne.entity.Person;

public class GetPersonAndPanId {

    static void main() {
        Person person = new PersonPanDao().getPersonAndPanByPersonId(989878);
        if(person!=null){
            System.out.println(person);

            Pan pan = person.getPan();

            if(pan!=null){
                System.out.println(pan.getDob());
            }else{
                System.out.println("Your pan is not issued yet...");
            }
        }else{
            System.out.println("given id is not found...");
        }
    }
}
