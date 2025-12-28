package model;

public abstract class Human {

    protected int age;
    protected String name;
    protected String email;

    public Human(int age, String name, String email) {
        this.age = age;
        this.name = name;
        this.email = email;
    }

    public void printName() {
        System.out.println("Name: " + name);
    }

    public String getEmail() {
        return email;
    }

    public abstract String getStatus();
}

