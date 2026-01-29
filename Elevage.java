import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Elevage {
    private List<Volaille> volailles = new ArrayList<>();

    public void enregistrerVolaille(Volaille volaille) {
        volailles.add(volaille);
    }

    public void afficherVolailles() {
        System.out.println("--- Tout l'élevage ---");
        for (Volaille v : volailles) {
            System.out.println("ID: " + v.getNumeroIdentification() + ", Poids: " + v.getPoids());
        }
    }

    // On trie les volailles prêtes à l'abattage par poids croissant et les affiche
    public void trierVolaillesAAbattre() {
        volailles.sort(Comparator.comparingDouble(Volaille::getPoids)); // Tri par poids croissant
        System.out.println("--- Volailles prêtes ---");
        for (Volaille v : volailles) {
            if (v.isPretAAbattre()) {
                System.out.println("ID: " + v.getNumeroIdentification() + " (" + v.getPoids() + "kg)");
            }
        }
    }

    // Calcule le prix total des volailles prêtes à l'abattage
    public void evaluerPrixTotal() {
        double total = 0;
        for (Volaille v : volailles) {
            if (v.isPretAAbattre()) {
                total += v.getPoids() * v.getPrixAuKilo();
            }
        }
        System.out.println("Prix total (valeur abattage) : " + total + " €");
    }

    public void calculerRevenusEstimes() {
        System.out.println("Estimation des revenus :");
        evaluerPrixTotal();
    }
}