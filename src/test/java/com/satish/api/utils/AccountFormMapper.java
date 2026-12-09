package com.satish.api.utils;

import com.satish.api.models.Account;
import java.util.LinkedHashMap;
import java.util.Map;

/** Converts model objects to the form-urlencoded contract required by this practice API. */
public final class AccountFormMapper {
    private AccountFormMapper() {}
    public static Map<String, Object> toForm(Account a) {
        Map<String, Object> form = new LinkedHashMap<>();
        form.put("name", a.getName()); form.put("email", a.getEmail()); form.put("password", a.getPassword());
        form.put("title", a.getTitle()); form.put("birth_date", a.getBirth_date());
        form.put("birth_month", a.getBirth_month()); form.put("birth_year", a.getBirth_year());
        form.put("firstname", a.getFirstname()); form.put("lastname", a.getLastname());
        form.put("company", a.getCompany()); form.put("address1", a.getAddress1());
        form.put("address2", a.getAddress2()); form.put("country", a.getCountry());
        form.put("zipcode", a.getZipcode()); form.put("state", a.getState());
        form.put("city", a.getCity()); form.put("mobile_number", a.getMobile_number());
        return form;
    }
}
