package com.atelier11.flyweight;

/**
 * Demonstration du pattern Flyweight dans un editeur de texte.
 *
 * Scenario : on insere 10 000 caracteres "A" (même style) + 5 caracteres
 * avec des styles differents. Sans Flyweight → 10 005 objets de style.
 * Avec Flyweight → seulement le nombre de styles DISTINCTS en memoire.
 */
public class Main {

    public static void main(String[] args) {

        StyleFactory   factory = new StyleFactory();
        EditeurTexte   editeur = new EditeurTexte(factory);

        System.out.println("\n");
        System.out.println("  Demonstration – Pattern Flyweight");
        System.out.println("\n");

        // ── Simulation : 10 000 caracteres "A" avec le même style ──────
        System.out.println("\n[1] Ajout de 10 000 caracteres 'A' (Times New Roman, 12, noir) ...");
        for (int i = 0; i < 10_000; i++) {
            editeur.ajouterCaractere('A', i / 80, i % 80,
                    "Times New Roman", 12, "noir", false, false);
        }

        // ── 5 caracteres avec des styles differents ─────────────────────
        System.out.println("\n[2] Ajout de 5 caracteres avec des styles varies ...");
        editeur.ajouterCaractere('B', 200, 0, "Arial",   14, "rouge", true,  false);
        editeur.ajouterCaractere('C', 200, 1, "Arial",   14, "rouge", true,  false); // reutilise
        editeur.ajouterCaractere('D', 200, 2, "Verdana", 10, "bleu",  false, true);
        editeur.ajouterCaractere('E', 200, 3, "Arial",   12, "noir",  false, false);
        editeur.ajouterCaractere('F', 200, 4, "Courier", 11, "vert",  true,  true);

        // ── Affichage d'un extrait (les 3 premiers + les 5 speciaux) ───
        System.out.println("\n[3] Aperçu du document (extrait) ...");
        StyleFactory   fApercu = new StyleFactory();
        EditeurTexte   apercu  = new EditeurTexte(fApercu);
        apercu.ajouterCaractere('A', 0,  0, "Times New Roman", 12, "noir",  false, false);
        apercu.ajouterCaractere('A', 0,  1, "Times New Roman", 12, "noir",  false, false);
        apercu.ajouterCaractere('A', 0,  2, "Times New Roman", 12, "noir",  false, false);
        apercu.ajouterCaractere('B', 1,  0, "Arial",           14, "rouge", true,  false);
        apercu.ajouterCaractere('C', 1,  1, "Arial",           14, "rouge", true,  false);
        apercu.ajouterCaractere('D', 1,  2, "Verdana",         10, "bleu",  false, true);
        apercu.ajouterCaractere('E', 1,  3, "Arial",           12, "noir",  false, false);
        apercu.ajouterCaractere('F', 1,  4, "Courier",         11, "vert",  true,  true);
        apercu.afficherDocument();
        fApercu.afficherCache();

        // ── Bilan memoire ───────────────────────────────────────────────
        System.out.println("\n");
        System.out.println("  BILAN MeMOIRE");
        System.out.println("\n");
        System.out.println("  Caracteres inseres        : " + editeur.getNombreCaracteres());
        System.out.println("  Styles crees (avec FW)    : " + factory.getNombreStylesCreees());
        System.out.println("  Styles crees (sans FW)    : " + editeur.getNombreCaracteres());
        System.out.printf ("  economie d'objets         : %,d objets evites%n",
                editeur.getNombreCaracteres() - factory.getNombreStylesCreees());
        factory.afficherCache();
        System.out.println("\n");
    }
}
