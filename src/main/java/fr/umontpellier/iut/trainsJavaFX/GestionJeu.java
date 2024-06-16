package fr.umontpellier.iut.trainsJavaFX;

import fr.umontpellier.iut.trainsJavaFX.vues.VueCarteEnGrand;
import fr.umontpellier.iut.trainsJavaFX.vues.VueChoix;
import fr.umontpellier.iut.trainsJavaFX.vues.VueDuJeu;

public class GestionJeu {

    private static IJeu jeu;
    private static VueCarteEnGrand vueCarteEnGrand;
    private static VueChoix vueChoix;
    private static VueDuJeu vueDuJeu;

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

    public static void setVueDuJeu(VueDuJeu vueDuJeu) {
        GestionJeu.vueDuJeu = vueDuJeu;
    }

    public static VueDuJeu getVueDuJeu() {
        return vueDuJeu;
    }
}
