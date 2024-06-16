package fr.umontpellier.iut.trainsJavaFX.vues;

import java.io.IOException;
import java.text.Normalizer;
import java.util.Locale;
import java.util.Objects;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

/**
 * Cette classe représente la vue d'une carte.
 * <p>
 * On y définit le listener à exécuter lorsque cette carte a été choisie par l'utilisateur
 */
public class VueCarte extends Pane {
    @FXML
    private ImageView imageCarte;
    @FXML
    private Label nbCarte;

    private IntegerProperty nbCartePresente;

    private final Carte carte;

    public VueCarte(Carte carte, IntegerProperty nbCarte) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/carte.fxml"));
            loader.setRoot(this);
            loader.setController(this);
            loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        nbCartePresente = nbCarte;
        this.carte = carte;

        createBindings();
    }

    public IntegerProperty nbCartePresenteProperty() {
        return nbCartePresente;
    }

    public ImageView getImageCarte() {
        return imageCarte;
    }

    public static String convertirNomCarte(String nomCarte) {
        String noAccents = Normalizer.normalize(nomCarte, Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return noAccents.toLowerCase(Locale.ROOT).replace(' ', '_');
    }

    public void createBindings(){
        imageCarte.setImage(new Image("images/cartes/" + convertirNomCarte(carte.getNom()) + ".jpg"));
        nbCarte.textProperty().bind(nbCartePresente.asString());
        this.setOnMouseEntered(e -> {
            GestionJeu.getVueCarteEnGrand().setVueCarte(this);
            GestionJeu.getVueCarteEnGrand().setVisible(true);
        });
        this.setOnMouseExited(e -> {
            GestionJeu.getVueCarteEnGrand().setVisible(false);
        });
    }

    public Label getNbCarte() {
        return nbCarte;
    }

    public void setNbCarte(Label nbCarte) {
        this.nbCarte = nbCarte;
    }

    public void setCarteChoisieListener(EventHandler<MouseEvent> quandCarteEstChoisie) {
        setOnMouseClicked(quandCarteEstChoisie);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VueCarte vueCarte = (VueCarte) o;
        return Objects.equals(carte, vueCarte.carte);
    }

    @Override
    public int hashCode() {
        return Objects.hash(carte);
    }

    public Carte getCarte() {
        return carte;
    }

}
