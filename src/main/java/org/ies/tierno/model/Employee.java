package org.ies.tierno.model;

public abstract class Employee {
    protected String nif;
    protected String name;
    protected String surname;
    protected int hoursWork;

    public Employee(String nif, String name, String surname, int hoursWork) {
        this.nif = nif;
        this.name = name;
        this.surname = surname;
        this.hoursWork = hoursWork;
    }

    public abstract void showInfo();

    public abstract void move(int hours);

}
