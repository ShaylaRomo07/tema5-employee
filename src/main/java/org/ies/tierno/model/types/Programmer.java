package org.ies.tierno.model.types;

import org.ies.tierno.model.Employee;

import java.util.Arrays;
import java.util.Objects;

public class Programmer extends Employee {
    private String[] programmingLanguages;
    private String proyect;

    public Programmer(String nif, String name, String surname, int hoursWork, String[] programmingLanguage, String proyect) {
        super(nif, name, surname, hoursWork);
        this.programmingLanguages = programmingLanguage;
        this.proyect = proyect;
    }

    public String[] getProgrammingLanguages() {
        return programmingLanguages;
    }

    public void setProgrammingLanguages(String[] programmingLanguages) {
        this.programmingLanguages = programmingLanguages;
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
        Programmer that = (Programmer) o;
        return Objects.deepEquals(programmingLanguages, that.programmingLanguages) && Objects.equals(proyect, that.proyect);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), Arrays.hashCode(programmingLanguages), proyect);
    }

    @Override
    public void showInfo() {
        System.out.println("Puesto: Programador");
        System.out.println("NIF: " + nif);
        System.out.println("Nombre: " + surname + ", " + name);
        System.out.println("Horas trabajadas: " + hoursWork);
        System.out.println("Lenguajes de programacion: ");
        for (String language : programmingLanguages) {
            System.out.println("    " + language);
        }
        System.out.println("Proyecto: " + proyect);
    }

    @Override
    public void move(int hours) {
        showInfo();
        System.out.println("Añadiendo " + hours + " horas");
        hoursWork = hoursWork + hours;
        showInfo();
    }

    public boolean knowLanguages(String language) {
        for (String languages : programmingLanguages) {
            if (language.equals(languages)) {
                return true;
            }
        }
        return false;
    }
}
