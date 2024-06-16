package fr.umontpellier.iut.trainsJavaFX;

import fr.umontpellier.iut.trainsJavaFX.vues.VueCarteEnGrand;
import fr.umontpellier.iut.trainsJavaFX.vues.VueChoix;

public class GestionJeu {

    private static IJeu jeu;
    private static VueCarteEnGrand vueCarteEnGrand;
    private static VueChoix vueChoix;

    public static void setJeu(IJeu jeu) {
        if (jeu != null)
            GestionJeu.jeu = jeu;
    }

    public static IJeu getJeu() {
        return jeu;
    }

    public static void setVueCarteEnGrand(VueCarteEnGrand vueCarteEnGrand) {
        GestionJeu.vueCarteEnGrand = vueCarteEnGrand;
    }

    public static VueCarteEnGrand getVueCarteEnGrand() {
        return vueCarteEnGrand;
    }

    public static void setVueChoix(VueChoix vueChoix) {
        GestionJeu.vueChoix = vueChoix;
    }

    public static VueChoix getVueChoix() {
        return vueChoix;
    }
}
