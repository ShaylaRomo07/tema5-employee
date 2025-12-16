package org.ies.tierno.model.types;

import org.ies.tierno.model.Employee;

import java.util.Objects;

public class ProductManager extends Employee {
    private String proyect;

    public ProductManager(String nif, String name, String surname, int hoursWork, String proyect) {
        super(nif, name, surname, hoursWork);
        this.proyect = proyect;
    }

    public String getProyect() {
        return proyect;
    }

    public void setProyect(String proyect) {
        this.proyect = proyect;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ProductManager that = (ProductManager) o;
        return Objects.equals(proyect, that.proyect);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), proyect);
    }

    @Override
    public void showInfo() {
        System.out.println("Puesto: Product Manager");
        System.out.println("NIF: " + nif);
        System.out.println("Nombre: " + surname + ", " + name);
        System.out.println("Horas trabajadas: " + hoursWork);
        System.out.println("Proyecto: " + proyect);
    }

    @Override
    public void move(int hours) {
        showInfo();
        System.out.println("Añadiendo " + hours + " horas");
        hoursWork = hoursWork + hours;
        showInfo();
    }
}
