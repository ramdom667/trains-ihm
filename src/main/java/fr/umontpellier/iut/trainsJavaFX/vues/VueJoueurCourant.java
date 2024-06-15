package fr.umontpellier.iut.trainsJavaFX.vues;

import java.io.IOException;
import java.util.Objects;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.IJoueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.Joueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

/**
 * Cette classe présente les éléments appartenant au joueur courant.
 * <p>
 * On y définit les bindings sur le joueur courant, ainsi que le listener à exécuter lorsque ce joueur change
 */
public class VueJoueurCourant extends HBox {
    @FXML
    private Label instruction;
    @FXML
    private Button passer;
    @FXML
    private HBox cartesEnMain;

    private EventHandler<? super MouseEvent> actionPasserParDefaut = (mouseEvent -> {
        System.out.println("Vous avez choisi Passer");
        GestionJeu.getJeu().passerAEteChoisi();
    });

    public VueJoueurCourant () {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/joueurCourant.fxml"));
            loader.setRoot(this);
            loader.setController(this);
            loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }

        creerBindings();
    }

    public void creerBindings() {
        GestionJeu.getJeu().joueurCourantProperty().addListener(new ChangeListener<>() {

            @Override
            public void changed(ObservableValue<? extends IJoueur> observable, IJoueur oldValue, IJoueur newValue) {
                System.out.println("JoueurCourant a changé");
                
                cartesEnMain.getChildren().clear();
                for (Carte carte : newValue.mainProperty()) {
                    VueCarte vueCarte = new VueCarte(carte, new SimpleIntegerProperty(5));
                    vueCarte.setOnMouseClicked(mouseEvent -> {
                        System.out.println("Carte de la main choisie");
                        newValue.uneCarteDeLaMainAEteChoisie(carte.getNom());
                    });
                    cartesEnMain.getChildren().add(vueCarte);
                }
            }
        });
        
        instruction.textProperty().bind(GestionJeu.getJeu().instructionProperty());

        passer.setOnMouseClicked(actionPasserParDefaut);

        ListChangeListener<Carte> changeListenerMain = new ListChangeListener<>() {
            @Override
            public void onChanged(Change<? extends Carte> c) {
                System.out.println("La main a changé");
                c.next();
                if (c.wasRemoved()) {
                    System.out.println("Un ou plusieurs éléments ont été retirés de la main");
                    for (Carte carte : c.getRemoved()) {
                        cartesEnMain.getChildren().remove(trouverVueCarte(carte));
                    }
                }
                if (c.wasAdded()) {
                    System.out.println("Un ou plusieurs éléments ont été ajoutés de la main");
                    for (Carte carte : c.getAddedSubList()) {
                        cartesEnMain.getChildren().add(new VueCarte(carte, new SimpleIntegerProperty(8)));
                    }
                }
            }
        };
        for (IJoueur joueur : GestionJeu.getJeu().getJoueurs()) {
            Joueur j = (Joueur) joueur;
            j.getMain().addListener(changeListenerMain);
        }
    }

    private VueCarte trouverVueCarte(Carte carteATrouver) {
        Integer idASupprimer = null;
        for (Node node : cartesEnMain.getChildren()) {
            VueCarte vueCarte = (VueCarte) node;
            if (vueCarte.getCarte().getNom().equals(carteATrouver.getNom())) {
                idASupprimer = cartesEnMain.getChildren().indexOf(vueCarte);
                break;
            }
        }
        if (Objects.isNull(idASupprimer))
            return null;
        return (VueCarte) cartesEnMain.getChildren().get(idASupprimer);
    }
}
