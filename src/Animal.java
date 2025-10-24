package tn.esprit.gestionzoo.entities;

public class Animal {
    private String nom;
    private String espece;
    private int age;

    public Animal(String nom, String espece, int age) {
        this.nom = nom;
        this.espece = espece;
        setAge(age);
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEspece() {
        return espece;
    }

    public void setEspece(String espece) {
        this.espece = espece;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("❌ L'âge d'un animal ne peut pas être négatif !");
        } else {
            this.age = age;
        }
    }

    @Override
    public String toString() {
        return nom + " (" + espece + ", " + age + " ans)";
    }
}
