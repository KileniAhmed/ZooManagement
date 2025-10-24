public class Zoo {
    private String nom;
    private Animal[] animals;
    private int nbAnimals; // compteur

    public Zoo(String nom, int capacite) {
        this.nom = nom;
        this.animals = new Animal[capacite];
        this.nbAnimals = 0;
    }

    // ✅ Instruction 10 : Ajouter un animal
    public boolean ajouterAnimal(Animal a) {
        if (nbAnimals < animals.length) {
            animals[nbAnimals] = a;
            nbAnimals++;
            return true; // ajout réussi
        } else {
            System.out.println("❌ Le zoo est plein, impossible d'ajouter : " + a.getNom());
            return false; // échec
        }
    }

    // ✅ Instruction 11.1 : Affichage de tous les animaux
    public void afficherAnimaux() {
        if (nbAnimals == 0) {
            System.out.println("Le zoo ne contient aucun animal.");
        } else {
            System.out.println("Animaux dans le zoo " + nom + " :");
            for (int i = 0; i < nbAnimals; i++) {
                System.out.println("- " + animals[i]);
            }
        }
    }

    // ✅ Instruction 11.2 : Recherche d’un animal par nom
    public Animal chercherAnimal(String nom) {
        for (int i = 0; i < nbAnimals; i++) {
            if (animals[i].getNom().equalsIgnoreCase(nom)) {
                return animals[i];
            }
        }
        return null; // pas trouvé
    }
}