package com.atelier11.flyweight;

/**
 * Objet leger representant un caractère dans l'editeur.
 * Ne stocke que l'etat EXTRINSÈQUE (valeur, position).
 * L'etat intrinsèque (style) est delegue au StyleCaractere partage.
 */
public class Caractere {

    // ── etat EXTRINSÈQUE (propre à chaque caractère) ─────────────────────
    private final char            valeur;
    private final int             ligne;
    private final int             colonne;

    // ── reference vers le FLYWEIGHT partage ──────────────────────────────
    private final StyleCaractere  style;

    public Caractere(char valeur, int ligne, int colonne, StyleCaractere style) {
        this.valeur  = valeur;
        this.ligne   = ligne;
        this.colonne = colonne;
        this.style   = style;
    }

    /** Delègue l'affichage au flyweight en lui passant l'etat extrinsèque. */
    public void afficher() {
        style.afficher(valeur, ligne, colonne);
    }
}
