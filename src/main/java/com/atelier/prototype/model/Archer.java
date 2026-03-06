package com.atelier.prototype.model;

public class Archer extends Personnage {

    public Archer(String nom) {
        super(nom, 90, 85, 35);
        this.type = "Archer";
        ajouterCompetence("Tir Précis");
        ajouterCompetence("Flèche Enflammée");
    }

    private Archer(Archer source) {
        super(source.nom, source.pointsDeVie, source.attaque, source.defense);
        this.type = source.type;
        this.competences.addAll(source.competences);
    }

    @Override
    public Archer cloner() {
        return new Archer(this);
    }
}
