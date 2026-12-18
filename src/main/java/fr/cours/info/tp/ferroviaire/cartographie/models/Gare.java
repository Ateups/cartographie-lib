package fr.cours.info.tp.ferroviaire.cartographie.models;

import java.util.ArrayList;
import java.util.List;

public class Gare {
    private String nom;
    private int nombreQuais;
    private List<Quai> quais = new ArrayList<>();

    public Gare() {
    }

    public Gare(String nom, int nombreQuais) {
        this.nom = nom;
        this.nombreQuais = nombreQuais;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNombreQuais() {
        return nombreQuais;
    }

    public void setNombreQuais(int nombreQuais) {
        this.nombreQuais = nombreQuais;
    }

    public void ajouterQuai(Quai quai) {
        if (quai != null) {
            this.quais.add(quai);
            this.nombreQuais = this.quais.size();
        }
    }

    public List<Quai> getQuais() {
        return quais;
    }

    public void setQuais(List<Quai> quais) {
        this.quais = quais;
    }
}
