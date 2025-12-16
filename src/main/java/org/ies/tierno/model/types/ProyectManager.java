package org.ies.tierno.model.types;

import org.ies.tierno.model.Employee;

public class ProyectManager extends Employee {
    private String[] proyects;

    public ProyectManager(String nif, String name, String surname, int hoursWork, String[] proyects) {
        super(nif, name, surname, hoursWork);
        this.proyects = proyects;
    }

    @Override
    public void showInfo() {
        System.out.println("Puesto: Jefe de proyecto");
        System.out.println("NIF: " + nif);
        System.out.println("Nombre: " + surname + ", " + name);
        System.out.println("Horas trabajadas: " + hoursWork);
        System.out.println("Proyecto: ");
        for (String proyect : proyects) {
            System.out.println("    " + proyect);
        }
    }

    @Override
    public void move(int hours) {
        showInfo();
        System.out.println("Añadiendo " + hours + " horas");
        hoursWork = hoursWork + hours;
        showInfo();
    }

    public boolean inProyect(String proyect1) {
        for (String proyect : proyects) {
            if (proyect1.equals(proyect)) {
                return true;
            }
        }
        return false;
    }
}
