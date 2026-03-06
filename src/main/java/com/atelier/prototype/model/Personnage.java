package com.atelier.prototype.model;

import java.util.List;
import java.util.ArrayList;

/**
 * Interface Prototype — définit le contrat de clonage commun.
 */
public abstract class Personnage implements Cloneable {

    protected String nom;
    protected int pointsDeVie;
    protected int attaque;
    protected int defense;
    protected List<String> competences;
    protected String type;

    public Personnage(String nom, int pointsDeVie, int attaque, int defense) {
        this.nom = nom;
        this.pointsDeVie = pointsDeVie;
        this.attaque = attaque;
        this.defense = defense;
        this.competences = new ArrayList<>();
    }

    /** Méthode prototype — chaque sous-classe se clone elle-même */
    public abstract Personnage cloner();

    public void ajouterCompetence(String competence) {
        this.competences.add(competence);
    }

    // ── Getters / Setters ────────────────────────────────────────────
    public String getNom()             { return nom; }
    public void   setNom(String nom)   { this.nom = nom; }
    public int    getPointsDeVie()     { return pointsDeVie; }
    public int    getAttaque()         { return attaque; }
    public int    getDefense()         { return defense; }
    public List<String> getCompetences() { return new ArrayList<>(competences); }
    public String getType()            { return type; }

    @Override
    public String toString() {
        return String.format("[%s] %s | PV:%d  ATK:%d  DEF:%d | Compétences:%s",
                type, nom, pointsDeVie, attaque, defense, competences);
    }

    /** Clone Java profond partagé par toutes les sous-classes */
    @Override
    protected Object clone() throws CloneNotSupportedException {
        Personnage copie = (Personnage) super.clone();
        copie.competences = new ArrayList<>(this.competences);
        return copie;
    }
}
