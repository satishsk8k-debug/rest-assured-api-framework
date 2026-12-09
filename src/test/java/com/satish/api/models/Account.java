package com.satish.api.models;

/** Encapsulated account model used by create/update API tests. */
public class Account {
    private String name, email, password, title, birth_date, birth_month, birth_year;
    private String firstname, lastname, company, address1, address2, country, zipcode, state, city, mobile_number;

    public Account(String name, String email, String password) {
        this.name = name; this.email = email; this.password = password;
        this.title = "Mr"; this.birth_date = "10"; this.birth_month = "5"; this.birth_year = "1995";
        this.firstname = "Satish"; this.lastname = "Automation"; this.company = "Portfolio";
        this.address1 = "Test Street"; this.address2 = "Sector 1"; this.country = "India";
        this.zipcode = "201301"; this.state = "Uttar Pradesh"; this.city = "Noida";
        this.mobile_number = "9999999999";
    }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getTitle() { return title; }
    public String getBirth_date() { return birth_date; }
    public String getBirth_month() { return birth_month; }
    public String getBirth_year() { return birth_year; }
    public String getFirstname() { return firstname; }
    public String getLastname() { return lastname; }
    public String getCompany() { return company; }
    public String getAddress1() { return address1; }
    public String getAddress2() { return address2; }
    public String getCountry() { return country; }
    public String getZipcode() { return zipcode; }
    public String getState() { return state; }
    public String getCity() { return city; }
    public String getMobile_number() { return mobile_number; }
}
