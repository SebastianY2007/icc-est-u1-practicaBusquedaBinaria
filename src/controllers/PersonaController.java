package controllers;

import models.Persona;

public class PersonaController {

    public Persona findByAge(Persona[] personas, int edad) {
        int izquierda = 0;
        int derecha = personas.length - 1;

        while (izquierda <= derecha) {

            printSubArray(personas, izquierda, derecha);

            int medio = izquierda + (derecha - izquierda) / 2;
            int valorMedio = personas[medio].getEdad();

            System.out.printf("\nbajo:%d    alto:%d    centro:%d    valorCentro:%d  -->  ", izquierda, derecha, medio, valorMedio);

            if (personas[medio].getEdad() == edad){
                System.out.println("Encontrado");
                return personas[medio];
            } 
            
            if (valorMedio < edad) {
                System.out.println("Derecha");
                izquierda = medio + 1;
            } else {
                System.out.println("Izquierda");
                derecha = medio - 1;
            }
            System.out.println();
        }
        return null;
    }

    public void sortByAge(Persona[] people) {
        for (int i = 0; i < people.length; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < people.length; j++) {
                if (people[j].getEdad() < people[indiceMenor].getEdad()) {
                    indiceMenor = j;
                }
            }
            if (i != indiceMenor) {
                Persona aux = people[indiceMenor];
                people[indiceMenor] = people[i];
                people[i] = aux;
            }
        } 
    }

    private void printSubArray(Persona[] personas, int inicio, int fin) {
        for (int i = inicio; i <= fin; i++) {
            System.out.print(personas[i].getEdad());
            if (i < fin) System.out.print(" | ");
        }
        System.out.println();
    }
}
