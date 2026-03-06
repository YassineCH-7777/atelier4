package com.atelier.prototype.model;

public class Guerrier extends Personnage {

    public Guerrier(String nom) {
        super(nom, 120, 75, 60);
        this.type = "Guerrier";
        ajouterCompetence("Frappe Puissante");
        ajouterCompetence("Bouclier");
    }

    /** Constructeur de copie interne */
    private Guerrier(Guerrier source) {
        super(source.nom, source.pointsDeVie, source.attaque, source.defense);
        this.type = source.type;
        this.competences.addAll(source.competences);
    }

    @Override
    public Guerrier cloner() {
        return new Guerrier(this);
    }
}
