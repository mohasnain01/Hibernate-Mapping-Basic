package com.google.OneToMany.dao;

import com.google.OneToMany.entity.Country;
import com.google.OneToMany.entity.States;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

import java.util.Queue;
import java.util.Set;

public class CountryStatesDao {

    EntityManager em = Persistence.createEntityManagerFactory("hibernate-mapping").createEntityManager();
    EntityTransaction et = em.getTransaction();

    public Country saveCountryStates(Country country, Set<States> states){

        et.begin();
        country.setStates(states);
        em.persist(country);
        et.commit();
        return country;
    }

    public boolean deleteCountryId(int id){
        Country country = em.find(Country.class, id);

        if(country!=null){
            et.begin();
            em.remove(country);
            et.commit();
            return true;
        }
        return false;
    }

    public boolean deleteStatesById(int stateId){
        States states = em.find(States.class, stateId);

        if(states!=null){
            et.begin();
            Query query =em.createNativeQuery("delete from country_states where states_id=?1");
            query.setParameter(1, stateId);
            query.executeUpdate();

            em.remove(states);
            et.commit();
            return true;
        }
        return false;
    }
}
