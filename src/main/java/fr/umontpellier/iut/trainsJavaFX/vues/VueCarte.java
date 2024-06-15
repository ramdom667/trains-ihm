package fr.umontpellier.iut.trainsJavaFX.vues;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
import javafx.beans.property.IntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

/**
 * Cette classe représente la vue d'une carte.
 * <p>
 * On y définit le listener à exécuter lorsque cette carte a été choisie par l'utilisateur
 */
public class VueCarte extends Pane {

    @FXML
    Pane cartePane;

    @FXML
    Label nbcarte;

    private final Carte carte;

    public VueCarte(Carte carte, IntegerProperty nbCarte) {
        this.carte = carte;
        cartePane.setStyle("-fx-background-image: '/images/cartes/"+carte.getNom()+".jpg'");
        createbindings(nbCarte);
    }

    public void createbindings(IntegerProperty nbCarte){
        nbcarte.textProperty().bind(nbCarte.asString());
    }

    public Label getNbcarte() {
        return nbcarte;
    }

    public void setCarteChoisieListener(EventHandler<MouseEvent> quandCarteEstChoisie) {
        setOnMouseClicked(quandCarteEstChoisie);
    }

}
