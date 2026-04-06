package com.atelier11.flyweight;

/**
 * FLYWEIGHT (etat intrinsèque partage).
 * Contient les proprietes immuables et partagees d'un style de caractère.
 * Une seule instance de StyleCaractere("Times New Roman",12,"noir",false,false)
 * est partagee par des millions de caractères ayant ce même style.
 */
public class StyleCaractere {

    // ── etat INTRINSÈQUE (partage, immuable) ─────────────────────────────
    private final String  police;
    private final int     taille;
    private final String  couleur;
    private final boolean gras;
    private final boolean italique;

    public StyleCaractere(String police, int taille, String couleur,
                          boolean gras, boolean italique) {
        this.police   = police;
        this.taille   = taille;
        this.couleur  = couleur;
        this.gras     = gras;
        this.italique = italique;
    }

    /** Affiche ce caractère avec l'etat EXTRINSÈQUE (position) fourni par le client. */
    public void afficher(char c, int ligne, int colonne) {
        System.out.printf(
            "  Char='%c'  pos=(%d,%d)  police=%-20s  taille=%2d  couleur=%-8s  gras=%-5s  italique=%s%n",
            c, ligne, colonne, police, taille, couleur, gras, italique
        );
    }

    /** Cle de cache — identifie de façon unique un style partage. */
    public String getCle() {
        return police + "-" + taille + "-" + couleur + "-" + gras + "-" + italique;
    }

    @Override
    public String toString() {
        return "StyleCaractere{" + getCle() + "}";
    }
}
