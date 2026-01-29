public class Canard extends Volaille {
    private double prixAuKilo;
    private double poidsAbattage;

    // Constructeur
    public Canard(double poids, String id, int age, double prixAuKilo, double poidsAbattage) {
        super(poids, id, age);
        this.prixAuKilo = prixAuKilo;
        this.poidsAbattage = poidsAbattage;
    }

    @Override
    public void enregistrerPrix(double prix) {
        this.prixAuKilo = prix;
    }

    @Override
    public double getPoidsAbattage() {
        return this.poidsAbattage;
    }

    @Override
    public double getPrixAuKilo() {
        return this.prixAuKilo;
    }
    
    public void majPrix(double nouveauPrix) {
        this.prixAuKilo = nouveauPrix;
    }

    public void afficherDetails() {
        System.out.println("Canard [" + numeroIdentification + "] - Poids: " + poids + "kg - Prix/kg: " + prixAuKilo + "€");
    }
}