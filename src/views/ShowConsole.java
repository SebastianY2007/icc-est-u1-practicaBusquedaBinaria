package views;

import models.Persona;

public class ShowConsole {
    public void showPersonResult(Persona persona, int edad) {
        if (persona == null) {
            System.out.println("La persona con la edad " + edad + " no fue encontrada.");
        } else {
            System.out.println("\nLa persona con la edad " + edad + " es " + persona.getNombre());
        }
    }
}
