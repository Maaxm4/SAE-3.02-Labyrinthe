package Controleur;

import modele.joueur.Progression;

public class ProgressionController {
    private Progression progression;

    public ProgressionController(Progression progression) {
        this.progression = progression;
    }
    public boolean[] getEtapesValidees() {
        boolean[] booleens = progression.recupererBooleens();
        return progression.recupererEtapeValider(booleens);
    }
}
