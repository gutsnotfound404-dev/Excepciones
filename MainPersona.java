package Persona.validacion;

public class MainPersona {

    public static void main(String[] args) {

        try {
            Persona p = new Persona(120);
            System.out.println("La edad de la persona es: " + p.getEdad());

        } catch (ErrorInvalidaException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

}
