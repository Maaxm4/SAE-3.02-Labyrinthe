package modele.labyrinthe;

public enum Difficulte {
    FACILE(0.3),   
    NORMAL(0.5),   
    DIFFICILE(0.8); 

    private final double pourcentage;

    Difficulte(double pourcentage) {
        this.pourcentage = pourcentage;
    }

    public double getPourcentage() {
        return pourcentage;
    }
}