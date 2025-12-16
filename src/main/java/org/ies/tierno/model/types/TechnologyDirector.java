package org.ies.tierno.model.types;

import org.ies.tierno.model.Employee;

public class TechnologyDirector extends Employee {
    public TechnologyDirector(String nif, String name, String surname, int hoursWork) {
        super(nif, name, surname, hoursWork);
    }

    @Override
    public void showInfo() {
        System.out.println("Puesto: Director de tecnologia");
        System.out.println("NIF: " + nif);
        System.out.println("Nombre: " + surname + ", " + name);
        System.out.println("Horas trabajadas: " + hoursWork);
    }

    @Override
    public void move(int hours) {
        showInfo();
        System.out.println("Añadiendo " + hours + " horas");
        hoursWork = hoursWork + hours;
        showInfo();
    }
}
