package com.airtribe.learntrack.entity;

public class Person {

    private int id;
    private String firstName;
    private String lastName;
    private String email;


    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public int getId(){
        return id;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getEmail(){
        if(email.equals(""))
            return null;
        return email;
    }

    public String getDisplayName(){
        return firstName+" "+lastName;
    }

}
