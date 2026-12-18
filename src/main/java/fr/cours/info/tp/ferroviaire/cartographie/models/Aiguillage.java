package fr.cours.info.tp.ferroviaire.cartographie.models;

public class Aiguillage {
    private int id;
    private Voie voieEntree;
    private Voie voieSortie;
    private boolean active;

    public Aiguillage() {
    }

    public Aiguillage(int id, Voie voieEntree, Voie voieSortie) {
        this.id = id;
        this.voieEntree = voieEntree;
        this.voieSortie = voieSortie;
        this.active = false;
    }

    public void basculer() {
        this.active = !this.active;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Voie getVoieEntree() {
        return voieEntree;
    }

    public void setVoieEntree(Voie voieEntree) {
        this.voieEntree = voieEntree;
    }

    public Voie getVoieSortie() {
        return voieSortie;
    }

    public void setVoieSortie(Voie voieSortie) {
        this.voieSortie = voieSortie;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}