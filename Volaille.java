public abstract class Volaille {
    // Protected au lieux de private pour permettre l'accès dans les sous-classes
    protected double poids;
    protected String numeroIdentification;
    protected int age;

    // Constructeur
    public Volaille(double poids, String numeroIdentification, int age) {
        this.poids = poids;
        this.numeroIdentification = numeroIdentification;
        this.age = age;
    }

    public double getPoids() {
        return poids;
    }

    public String getNumeroIdentification() {
        return numeroIdentification;
    }

    public boolean isPretAAbattre() {
        return this.poids >= this.getPoidsAbattage();
    }

    // On utilise des méthodes abstraites pour le polymorphisme et car chaque type de volaille a son propre prix au kilo et poids d'abattage
    // L'abstract va permettre d'obliger les sous-classes à implémenter ces méthodes

    public abstract void enregistrerPrix(double prix);

    public abstract double getPoidsAbattage();
    public abstract double getPrixAuKilo();
}