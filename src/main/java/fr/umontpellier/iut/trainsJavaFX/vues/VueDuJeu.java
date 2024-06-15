package fr.umontpellier.iut.trainsJavaFX.vues;

import java.util.ArrayList;

import fr.umontpellier.iut.trainsJavaFX.*;
import fr.umontpellier.iut.trainsJavaFX.mecanique.Joueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
import javafx.collections.ListChangeListener;
import javafx.scene.layout.*;

/**
 * Cette classe correspond à la fenêtre principale de l'application.
 *
 * Elle est initialisée avec une référence sur la partie en cours (Jeu).
 * <p>
 * On y définit les bindings sur les éléments internes qui peuvent changer
 * (le joueur courant, ses cartes en main, son score, ...)
 * ainsi que les listeners à exécuter lorsque ces éléments changent
 */
public class VueDuJeu extends BorderPane {

    private final IJeu jeu;
    private VuePlateau plateau;
    private VueJoueurCourant joueurCourant;
    private VueAutresJoueurs autresJoueurs;
    private VueResultats resultats;

    public VueDuJeu(IJeu jeu) {
        this.jeu = jeu;
        plateau = new VuePlateau();
        Pane contener = new Pane();
        contener.getChildren().add(plateau);
        setCenter(contener);

        joueurCourant = new VueJoueurCourant();
        setBottom(joueurCourant);

        autresJoueurs = new VueAutresJoueurs();
    }

    public void creerBindings() {
        plateau.prefWidthProperty().bind(getScene().widthProperty());
        plateau.prefHeightProperty().bind(getScene().heightProperty());
        plateau.creerBindings();

        joueurCourant.creerBindings();

        /*ListChangeListener<Carte> changeListenerMain = new ListChangeListener<>() {
            @Override
            public void onChanged(Change<? extends Carte> c) {
                System.out.println("La main a changé");
                c.next();
                if (c.wasRemoved()) {
                    System.out.println("Un ou plusieurs éléments ont été retiré de la main");
                    for (Carte carte : c.getRemoved()) {
                        cartesEnMain.getChildren().remove(trouverVueCarte(carte));
                    }
                }
            }
        };
        for (IJoueur joueur : GestionJeu.getJeu().getJoueurs()) {
            Joueur j = (Joueur) joueur;
            j.getMain().addListener(changeListenerMain);
        }*/
    }

    public IJeu getJeu() {
        return jeu;
    }
}
