package fr.umontpellier.iut.trainsJavaFX.vues;

import java.io.IOException;
import java.util.Objects;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.IJoueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.Joueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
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
    private Label instruction;
    private Label nomJoueur;
    @FXML
    private Button passer;
    private HBox cartesEnMain;

    EventHandler<? super MouseEvent> actionPasserParDefaut = (mouseEvent -> {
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

        nomJoueur = new Label();
        nomJoueur.setStyle("-fx-font-size:30");
        getChildren().add(nomJoueur);

        instruction = new Label();
        instruction.setStyle("-fx-font-size:20");
        getChildren().add(instruction);

        cartesEnMain = new HBox();
        getChildren().add(cartesEnMain);
    }

    public void creerBindings() {
        GestionJeu.getJeu().joueurCourantProperty().addListener(new ChangeListener<>() {

            @Override
            public void changed(ObservableValue<? extends IJoueur> observable, IJoueur oldValue, IJoueur newValue) {
                System.out.println("JoueurCourant a changé");
                nomJoueur.setText("Joueur courant : " + newValue.getNom());

                cartesEnMain.getChildren().clear();
                for (Carte carte : newValue.mainProperty()) {
                    Button b = new Button(carte.getNom());
                    b.setOnMouseClicked(mouseEvent -> {
                        System.out.println("Carte de la main choisie");
                        newValue.uneCarteDeLaMainAEteChoisie(b.getText());;
                    });
                    cartesEnMain.getChildren().add(b);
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
                    System.out.println("Un ou plusieurs éléments ont été retiré de la main");
                    for (Carte carte : c.getRemoved()) {
                        cartesEnMain.getChildren().remove(trouverBoutonCarte(carte));
                    }
                }
            }
        };
        for (IJoueur joueur : GestionJeu.getJeu().getJoueurs()) {
            Joueur j = (Joueur) joueur;
            j.getMain().addListener(changeListenerMain);
        }
    }

    private Button trouverBoutonCarte(Carte carteATrouver) {
        Integer idASupprimer = null;
        for (Node node : cartesEnMain.getChildren()) {
            Button button = (Button) node;
            if (button.getText().equals(carteATrouver.getNom())) {
                idASupprimer = cartesEnMain.getChildren().indexOf(button);
                break;
            }
        }
        if (Objects.isNull(idASupprimer))
            return null;
        return (Button) cartesEnMain.getChildren().get(idASupprimer);
    }
}
