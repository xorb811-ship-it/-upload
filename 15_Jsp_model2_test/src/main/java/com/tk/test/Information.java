package com.tk.test;

public class Information {
    private String name;
    private String gender;
    private int age;
    private String interest;

    public Information() {

    }

    public Information(String name, String gender, int age, String interest) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.interest = interest;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getInterest() {
        return interest;
    }

    public void setInterest(String interest) {
        this.interest = interest;
    }
}
