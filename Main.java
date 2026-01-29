public class Main {
    public static void main(String[] args) {
        Elevage elevage = new Elevage();

        // Poulet : 1.2kg pour être abattu. Prix : 10€/kg
        Poulet p1 = new Poulet(1.1, "P001", 4, 10.0, 1.2); // Pas prêt
        Poulet p2 = new Poulet(1.5, "P002", 6, 10.0, 1.2); // Prêt

        // Canard : 1.5kg pour être abattu. Prix : 15€/kg
        Canard c1 = new Canard(1.4, "C001", 5, 15.0, 1.5); // Pas prêt
        Canard c2 = new Canard(2.0, "C002", 8, 15.0, 1.5); // Prêt (Bien gras !)

        elevage.enregistrerVolaille(p1);
        elevage.enregistrerVolaille(p2);
        elevage.enregistrerVolaille(c1);
        elevage.enregistrerVolaille(c2);

        elevage.afficherVolailles();

        System.out.println("\n>> Inflation ! Le canard passe à 18€/kg.");
        c2.majPrix(18.0);

        elevage.trierVolaillesAAbattre();

        elevage.calculerRevenusEstimes();
    }
}