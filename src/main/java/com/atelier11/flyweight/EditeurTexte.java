package com.atelier11.flyweight;

import java.util.ArrayList;
import java.util.List;

/**
 * Client / Contexte du pattern Flyweight.
 * Gere la liste des caracteres et utilise StyleFactory
 * pour obtenir (ou réutiliser) les styles partagés.
 */
public class EditeurTexte {

    private final List<Caractere> document = new ArrayList<>();
    private final StyleFactory    factory;

    public EditeurTexte(StyleFactory factory) {
        this.factory = factory;
    }

    /** Ajoute un caractere au document en récupérant le style partagé. */
    public void ajouterCaractere(char valeur, int ligne, int colonne,
                                  String police, int taille, String couleur,
                                  boolean gras, boolean italique) {
        StyleCaractere style = factory.getStyle(
                police, taille, couleur, gras, italique);
        document.add(new Caractere(valeur, ligne, colonne, style));
    }

    /** Affiche tous les caracteres du document. */
    public void afficherDocument() {
        System.out.println("\n=== Contenu du document (" + document.size() + " caracteres) ===");
        document.forEach(Caractere::afficher);
    }

    public int getNombreCaracteres() { return document.size(); }
}
