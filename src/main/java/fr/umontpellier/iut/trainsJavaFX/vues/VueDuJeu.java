package fr.umontpellier.iut.trainsJavaFX.vues;

import fr.umontpellier.iut.trainsJavaFX.*;
import javafx.geometry.Pos;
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
    private VBox vboxJoueurs;
    private VueChoix vueChoix;
    private VueResultats vueResultats;

    public VueDuJeu(IJeu jeu) {
        rot = new BorderPane();
        this.jeu = jeu;

        plateau = new VuePlateau();
        Pane contener = new Pane();
        contener.getChildren().add(plateau);

        reserve = new VueReserve();

        joueurCourant = new VueJoueurCourant();

        autresJoueurs = new VueAutresJoueurs();

        vboxJoueurs = new VBox(joueurCourant, autresJoueurs);
        vboxJoueurs.setAlignment(Pos.CENTER);

        vueCarteEnGrand = new VueCarteEnGrand();
        GestionJeu.setVueCarteEnGrand(vueCarteEnGrand);
        vueChoix = new VueChoix();
        GestionJeu.setVueChoix(vueChoix);
        
        rot.setCenter(contener);
        rot.setRight(reserve);
        rot.setBottom(vboxJoueurs);

        this.getChildren().addAll(rot, vueChoix, vueCarteEnGrand);
        setAlignment(vueChoix, Pos.BOTTOM_LEFT);
        
        vueCarteEnGrand.setVisible(false);
        vueChoix.setVisible(false);
    }

    public void creerBindings() {
        plateau.prefWidthProperty().bind(getScene().widthProperty());
        plateau.prefHeightProperty().bind(getScene().heightProperty());
        plateau.creerBindings();
    }

    public void ajouterResultats(VueResultats vueResultats) {
        this.vueResultats = vueResultats;
    }

    public IJeu getJeu() {
        return jeu;
    }
}
