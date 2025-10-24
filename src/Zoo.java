package tn.esprit.gestionzoo.entities;

public class Zoo {
    private String name;
    private String city;
    private int nbrCages;
    private Animal[] animals;
    private int nbAnimals;

    // ✅ Constructeur avec paramètres
    public Zoo(String name, String city, int nbrCages) {
        setName(name);
        this.city = city;
        this.nbrCages = nbrCages;
        this.animals = new Animal[nbrCages];
        this.nbAnimals = 0;
    }

    // ✅ Getter / Setter sécurisés
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ Le nom du zoo ne doit pas être vide !");
        } else {
            this.name = name;
        }
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNbrCages() {
        return nbrCages;
    }

    public void setNbrCages(int nbrCages) {
        this.nbrCages = nbrCages;
    }

    // ✅ Vérifie si le zoo est plein
    public boolean isZooFull() {
        return nbAnimals >= animals.length;
    }

    // ✅ Ajouter un animal (avec vérification du remplissage)
    public boolean addAnimal(Animal a) {
        if (isZooFull()) {
            System.out.println("❌ Le zoo est plein, impossible d’ajouter " + a.getNom());
            return false;
        } else {
            animals[nbAnimals] = a;
            nbAnimals++;
            System.out.println("✅ Animal ajouté avec succès : " + a.getNom());
            return true;
        }
    }

    // ✅ Afficher les animaux
    public void afficherAnimaux() {
        if (nbAnimals == 0) {
            System.out.println("Le zoo ne contient aucun animal.");
        } else {
            System.out.println("Animaux dans le zoo " + name + " :");
            for (int i = 0; i < nbAnimals; i++) {
                System.out.println("- " + animals[i]);
            }
        }
    }

    // ✅ Recherche d’un animal par nom
    public Animal chercherAnimal(String nom) {
        for (int i = 0; i < nbAnimals; i++) {
            if (animals[i].getNom().equalsIgnoreCase(nom)) {
                return animals[i];
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                ", nbAnimals=" + nbAnimals +
                '}';
    }
}
