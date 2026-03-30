package com.tk.mbi;

public class Person {
    private String name ;
    private int weight;
    private double height;
    private int age;
    private String bmi;
    private String bmiResult;


    public Person(){

    }
    public Person(String name, int weight, double height, int age, String bmi, String bmiResult) {
        this.name = name;
        this.weight = weight;
        this.height = height;
        this.age = age;
        this.bmi = bmi;
        this.bmiResult = bmiResult;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getBmi() {
        return bmi;
    }

    public void setBmi(String bmi) {
        this.bmi = bmi;
    }

    public String getBmiResult() {
        return bmiResult;
    }

    public void setBmiResult(String bmiResult) {
        this.bmiResult = bmiResult;
    }
}
