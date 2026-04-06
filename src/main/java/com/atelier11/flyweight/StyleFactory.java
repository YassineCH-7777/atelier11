package com.atelier11.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * FLYWEIGHT FACTORY — cache central des styles partages.
 * Garantit qu'un seul objet StyleCaractere existe pour chaque combinaison
 * de proprietes, evitant toute duplication en memoire.
 */
public class StyleFactory {

    private final Map<String, StyleCaractere> cache = new HashMap<>();

    /**
     * Retourne le flyweight correspondant aux paramètres donnes.
     * Cree l'objet uniquement s'il n'existe pas encore dans le cache.
     */
    public StyleCaractere getStyle(String police, int taille, String couleur,
                                   boolean gras, boolean italique) {
        String cle = police + "-" + taille + "-" + couleur + "-" + gras + "-" + italique;

        if (!cache.containsKey(cle)) {
            System.out.println("  [Factory] Creation d'un nouveau style : " + cle);
            cache.put(cle, new StyleCaractere(police, taille, couleur, gras, italique));
        }
        return cache.get(cle);
    }

    public int getNombreStylesCreees() { return cache.size(); }

    public void afficherCache() {
        System.out.println("\n=== Cache StyleFactory (" + cache.size() + " style(s) unique(s)) ===");
        cache.forEach((k, v) -> System.out.println("  " + k));
    }
}
