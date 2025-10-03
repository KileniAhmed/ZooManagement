public class Main {
    public static void main(String[] args) {

        Animal dragon = new Animal("Légendaire", "Dragon", 100, true);
        Animal elephant = new Animal("Éléphantidé", "Éléphant", 12, true);
        Animal crocodile = new Animal("Reptile", "Crocodile", 8, false);

        System.out.println(" Liste des animaux ");
        dragon.displayAnimal();
        elephant.displayAnimal();
        crocodile.displayAnimal();

        System.out.println();

        Zoo myZoo = new Zoo("My Amazing Zoo", "Tunis", 25);

        System.out.println(" Informations du zoo ");
        myZoo.displayZoo();

        System.out.println();
        System.out.println(" Test ");
        System.out.println(myZoo);
        System.out.println(dragon);
    }
}
