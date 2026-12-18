package fr.cours.info.tp.ferroviaire.cartographie.models;

public class Voie {
    private int numero;
    private int vitesseMax;
    private boolean sensUnique;


    public Voie() {
        this.sensUnique = true;
    }

    public Voie(int numero, int vitesseMax) {
        this.numero = numero;
        this.vitesseMax = vitesseMax;
        this.sensUnique = true;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getVitesseMax() {
        return vitesseMax;
    }

    public void setVitesseMax(int vitesseMax) {
        this.vitesseMax = vitesseMax;
    }

    public boolean isSensUnique() {
        return sensUnique;
    }

    public void setSensUnique(boolean sensUnique) {
        this.sensUnique = sensUnique;
    }
}