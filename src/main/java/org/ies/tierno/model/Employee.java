package org.ies.tierno.model;

import java.util.Objects;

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

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getHoursWork() {
        return hoursWork;
    }

    public void setHoursWork(int hoursWork) {
        this.hoursWork = hoursWork;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return hoursWork == employee.hoursWork && Objects.equals(nif, employee.nif) && Objects.equals(name, employee.name) && Objects.equals(surname, employee.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nif, name, surname, hoursWork);
    }

    public abstract void showInfo();

    public abstract void move(int hours);

}
