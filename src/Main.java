package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("EspritZoo", "Ariana", 3);

        Animal lion = new Animal("Simba", "Lion", 5);
        Animal tigre = new Animal("Shere Khan", "Tigre", 7);
        Animal singe = new Animal("George", "Singe", 2);
        Animal elephant = new Animal("Dumbo", "Éléphant", 10);

        zoo.addAnimal(lion);
        zoo.addAnimal(tigre);
        zoo.addAnimal(singe);
        zoo.addAnimal(elephant); // devrait afficher que le zoo est plein

        zoo.afficherAnimaux();
    }
}
