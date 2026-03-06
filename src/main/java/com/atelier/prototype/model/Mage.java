package com.atelier.prototype.model;

public class Mage extends Personnage {

    public Mage(String nom) {
        super(nom, 70, 95, 20);
        this.type = "Mage";
        ajouterCompetence("Boule de Feu");
        ajouterCompetence("Téléportation");
        ajouterCompetence("Bouclier Magique");
    }

    private Mage(Mage source) {
        super(source.nom, source.pointsDeVie, source.attaque, source.defense);
        this.type = source.type;
        this.competences.addAll(source.competences);
    }

    @Override
    public Mage cloner() {
        return new Mage(this);
    }
}
