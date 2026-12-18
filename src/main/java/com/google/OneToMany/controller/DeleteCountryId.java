package com.google.OneToMany.controller;

import com.google.OneToMany.dao.CountryStatesDao;

public class DeleteCountryId {

    static void main() {
        boolean b = new CountryStatesDao().deleteCountryId(91);
        String msg = b?"deleted":"given country id not found";

        System.out.println(msg);
    }
}
