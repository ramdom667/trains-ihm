package fr.umontpellier.iut.trainsJavaFX.vues;

import java.util.Objects;

import fr.umontpellier.iut.trainsJavaFX.*;
import fr.umontpellier.iut.trainsJavaFX.mecanique.*;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.*;
import javafx.beans.value.*;
import javafx.collections.*;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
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
public class VueDuJeu extends VBox {

    private final IJeu jeu;
    private VuePlateau plateau;
    private Label instruction;
    private Label nomJoueur;
    private Button passer;
    private HBox cartesEnMain;

    EventHandler<? super MouseEvent> actionPasserParDefaut = (mouseEvent -> {
        System.out.println("Vous avez choisi Passer");
        getJeu().passerAEteChoisi();
    });

    public VueDuJeu(IJeu jeu) {
        this.jeu = jeu;
        plateau = new VuePlateau();
        getChildren().add(plateau);

        nomJoueur = new Label();
        nomJoueur.setStyle("-fx-font-size:30");
        getChildren().add(nomJoueur);

        instruction = new Label();
        instruction.setStyle("-fx-font-size:20");
        getChildren().add(instruction);

        passer = new Button("Passer");
        getChildren().add(passer);

        cartesEnMain = new HBox();
        getChildren().add(cartesEnMain);
    }

    public void creerBindings() {
        plateau.prefWidthProperty().bind(getScene().widthProperty());
        plateau.prefHeightProperty().bind(getScene().heightProperty());
        plateau.creerBindings();

        getJeu().joueurCourantProperty().addListener(new ChangeListener<>() {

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
        
        instruction.textProperty().bind(getJeu().instructionProperty());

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
        for (IJoueur joueur : getJeu().getJoueurs()) {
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

    public IJeu getJeu() {
        return jeu;
    }
}
