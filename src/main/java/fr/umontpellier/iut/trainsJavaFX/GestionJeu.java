package fr.umontpellier.iut.trainsJavaFX;

import fr.umontpellier.iut.trainsJavaFX.vues.VueCarteEnGrand;

public class GestionJeu {

    private static IJeu jeu;
    private static VueCarteEnGrand vueCarteEnGrand;

    public static void setJeu(IJeu jeu) {
        if (jeu != null)
            GestionJeu.jeu = jeu;
    }

    public static void setVueCarteEnGrand(VueCarteEnGrand vueCarteEnGrand) {
        GestionJeu.vueCarteEnGrand = vueCarteEnGrand;
    }

    public static IJeu getJeu() {
        return jeu;
    }

    public static VueCarteEnGrand getVueCarteEnGrand() {
        return vueCarteEnGrand;
    }
}
