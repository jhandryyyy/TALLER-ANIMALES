package interfaces;

import interfaces.Animal;

public class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public String tipoAnimal() {
        return "perro";
    }

    @Override
    public String comunicarse() {
        return "ladra";
    }
}