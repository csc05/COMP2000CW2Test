package com.example.libraryapp.model;

public class Member {
    public String username;
    public String firstname;
    public String lastname;
    public String email;
    public String contact;
    public String membership_end_date;

    @Override public String toString() {
        return firstname + " " + lastname + " (" + username + ")";
    }
}
