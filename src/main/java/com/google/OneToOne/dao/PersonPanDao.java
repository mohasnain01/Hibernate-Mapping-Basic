package com.google.OneToOne.dao;

import com.google.OneToOne.entity.Pan;
import com.google.OneToOne.entity.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.List;

public class PersonPanDao {
    EntityManager em = Persistence.createEntityManagerFactory("OneToOne").createEntityManager();
    EntityTransaction et = em.getTransaction();

    public Person savePersonPan(Person person, Pan pan){
        if (person != null) {

            System.out.println("pass correct object...");
            return null;
        }
        et.begin();
        em.persist(pan);
        person.setPan(pan);
        em.persist(person);
        et.commit();
        return person;
    }

    public Person getPersonAndPanByPersonId(int personId){
        return em.find(Person.class, personId);
    }

    public List getAllPersonAndAssociatePan(){
        return em.createQuery("from Person").getResultList();
    }

    public Pan getPersonAndPanByPanNumber(String panNumber){
        return em.find(Pan.class, panNumber);
    }
}
