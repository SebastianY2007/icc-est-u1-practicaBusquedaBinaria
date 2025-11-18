import controllers.PersonaController;
import models.Persona;
import views.ShowConsole;

public class App {
    public static void main(String[] args) throws Exception {
        ShowConsole showConsole = new ShowConsole();

        Persona[] personas = new Persona[] {
            new Persona("Pablo", 4),
            new Persona("Maria", 5),
            new Persona("Juan", 18),
            new Persona("David", 60),
            new Persona("Mateo", 25),
            new Persona("Diego", 12),
            new Persona("Ana", 8),
            new Persona("Alicia", 9),
            new Persona("Jaime", 40)
        };

        PersonaController personaController = new PersonaController();

        personaController.sortByAge(personas);

        Persona resultado = personaController.findByAge(personas, 18);
        showConsole.showPersonResult(resultado, 18);
    }
}
