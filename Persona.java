package Persona.validacion;

public class Persona {

    // Atributo
    int edad;

    public Persona(int edad) {
        if (edad <0){
            throw new ErrorInvalidaExeption("La edad no puede ser un numero negativo");
        }
    }

    if(edad>120)

    {
        throw new ErrorInvalidaExeption("La edad no puede ser mayor a 120 años");
    }this.edad=edad;

    public int getEdad() {
        return edad;
    }

}
