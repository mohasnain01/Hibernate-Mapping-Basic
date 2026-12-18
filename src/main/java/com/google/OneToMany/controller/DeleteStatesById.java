package com.google.OneToMany.controller;

import com.google.OneToMany.dao.CountryStatesDao;

public class DeleteStatesById {

    static void main() {
        boolean b = new CountryStatesDao().deleteCountryId(124);
    }
}
