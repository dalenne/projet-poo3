package main.Modele;

public class FruitPicker extends Machine.Recolteuse {
    private static final int CAPACITE_MAX = 15; // Capacité maximale de l'inventaire
    private Ressource[] inventaire;
    private int quantiteActuelle;

    public FruitPicker(Joueur joueur) {
        super(joueur);
        this.inventaire = new Ressource[CAPACITE_MAX];
        this.quantiteActuelle = 0;
    }

    @Override
    public boolean isInventoryFull() {
        // Vérifie si la quantité actuelle dans l'inventaire a atteint la capacité maximale
        return quantiteActuelle >= CAPACITE_MAX;
    }
}