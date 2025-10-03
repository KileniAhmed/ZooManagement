import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Entrez le nom du zoo : ");
        String zooName = input.nextLine();

        while (zooName.isEmpty()) {
            System.out.print("Le nom du zoo ne peut pas être vide. Entrez à nouveau : ");
            zooName = input.nextLine();
        }

        System.out.print("Entrez le nombre de cages : ");
        int nbrCages = input.nextInt();
        while (nbrCages <= 0) {
            System.out.print("Le nombre de cage doit être positif. Entrez à nouveau : ");
            nbrCages = input.nextInt();
        }

        System.out.println("Le zoo " + zooName + " contient " + nbrCages + " cages.");
        input.close();
    }
}

