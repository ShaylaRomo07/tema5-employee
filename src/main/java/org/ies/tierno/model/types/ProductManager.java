package org.ies.tierno.model.types;

import org.ies.tierno.model.Employee;

public class ProductManager extends Employee {
    private String proyect;

    public ProductManager(String nif, String name, String surname, int hoursWork, String proyect) {
        super(nif, name, surname, hoursWork);
        this.proyect = proyect;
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
