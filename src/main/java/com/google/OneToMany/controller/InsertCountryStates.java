package com.google.OneToMany.controller;

import com.google.OneToMany.dao.CountryStatesDao;
import com.google.OneToMany.entity.Country;
import com.google.OneToMany.entity.States;

import java.util.HashSet;
import java.util.Set;

public class InsertCountryStates {

    static void main() {
        CountryStatesDao countryStatesDao = new CountryStatesDao();
        States states1 = new States();

        states1.setId(123);
        states1.setName("UttarPradesh");
        states1.setCapital("Lucknow");
        states1.setPopulation(23000000);
        states1.setBudget(100000000000000000l);

        States states2 = new States();

        states2.setId(12345);
        states2.setName("Bihar");
        states2.setCapital("Patna");
        states2.setPopulation(130000000);
        states2.setBudget(120000000000000l);

        Set<States> states = new HashSet<States>();
        states.add(states1);
        states.add(states2);

        Country country = new Country();
        country.setId(91);
        country.setName("India");
        country.setCapital("New-Delhi");
        country.setNoOfStates(29);

        countryStatesDao.saveCountryStates(country, states);
    }

}
