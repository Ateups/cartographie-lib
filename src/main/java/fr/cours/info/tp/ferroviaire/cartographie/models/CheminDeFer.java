package fr.cours.info.tp.ferroviaire.cartographie.models;

import java.util.ArrayList;
import java.util.List;


public class CheminDeFer {
    private double distance;
    private Gare gareDepart;
    private Gare gareArrivee;
    private List<Voie> voies;


    public CheminDeFer() {
        this.voies = new ArrayList<>();
    }


    public CheminDeFer(Gare gareDepart, Gare gareArrivee, double distance) {
        this.gareDepart = gareDepart;
        this.gareArrivee = gareArrivee;
        this.distance = distance;
        this.voies = new ArrayList<>();
    }

    public void ajouterVoie(Voie voie) {
        if (voie != null) {
            this.voies.add(voie);
        }
    }

    public double calculerDistance() {
        return this.distance;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public Gare getGareDepart() {
        return gareDepart;
    }

    public void setGareDepart(Gare gareDepart) {
        this.gareDepart = gareDepart;
    }

    public Gare getGareArrivee() {
        return gareArrivee;
    }

    public void setGareArrivee(Gare gareArrivee) {
        this.gareArrivee = gareArrivee;
    }

    public List<Voie> getVoies() {
        return voies;
    }

    public void setVoies(List<Voie> voies) {
        this.voies = voies;
    }
}