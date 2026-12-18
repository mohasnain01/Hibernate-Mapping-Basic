package com.google.OneToOne.controller;

import com.google.OneToOne.dao.PersonPanDao;
import com.google.OneToOne.entity.Person;

import java.util.List;

public class GetAllPersonAndPan {
    static void main() {
        List<Person> persons = new PersonPanDao().getAllPersonAndAssociatePan();

        if(!persons.isEmpty()){
            for(Person person : persons){
                if(person.getPan()!=null){
                    System.out.println(person);
                }
            }
        }else{
            System.out.println("no Data found...");
        }
    }

}
