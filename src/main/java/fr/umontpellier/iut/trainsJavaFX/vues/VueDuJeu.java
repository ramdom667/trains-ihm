package fr.umontpellier.iut.trainsJavaFX.vues;

import java.util.ArrayList;

import fr.umontpellier.iut.trainsJavaFX.*;
import fr.umontpellier.iut.trainsJavaFX.mecanique.Joueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.TrainDeMarchandises;
import javafx.beans.property.SimpleIntegerProperty;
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
public class VueDuJeu extends StackPane {

    private final IJeu jeu;
    private BorderPane rot;
    private VueCarteEnGrand vueCarteEnGrand;
    private VuePlateau plateau;
    private VueJoueurCourant joueurCourant;
    private VueAutresJoueurs autresJoueurs;
    private VueReserve reserve;
    private VueResultats resultats;

    public VueDuJeu(IJeu jeu) {
        rot = new BorderPane();
        this.jeu = jeu;

        plateau = new VuePlateau();
        Pane contener = new Pane();
        contener.getChildren().add(plateau);

        reserve = new VueReserve();

        joueurCourant = new VueJoueurCourant();

        autresJoueurs = new VueAutresJoueurs();

        VBox vboxJoueurs = new VBox(joueurCourant, autresJoueurs);

        vueCarteEnGrand = new VueCarteEnGrand();
        GestionJeu.setVueCarteEnGrand(vueCarteEnGrand);
        
        rot.setCenter(contener);
        rot.setRight(reserve);
        rot.setBottom(vboxJoueurs);

        this.getChildren().addAll(rot, vueCarteEnGrand);
        
        vueCarteEnGrand.setVisible(false);
    }

    public void creerBindings() {
        plateau.prefWidthProperty().bind(getScene().widthProperty());
        plateau.prefHeightProperty().bind(getScene().heightProperty());
        plateau.creerBindings();
    }

    public IJeu getJeu() {
        return jeu;
    }
}
