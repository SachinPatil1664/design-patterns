package com.sachin.builder;

public class Demo {
    public static void main(String[] args) {
        User user = new User.UserBuilder("AAAA").setLastName("BBBB").build();
        System.out.println(user);

    }
}
