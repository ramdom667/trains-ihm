package fr.umontpellier.iut.trainsJavaFX.vues;

import java.io.IOException;
import java.util.*;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.IJoueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.Joueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

/**
 * Cette classe présente les éléments appartenant au joueur courant.
 * <p>
 * On y définit les bindings sur le joueur courant, ainsi que le listener à exécuter lorsque ce joueur change
 */
public class VueJoueurCourant extends HBox {
    @FXML
    private Label instruction,nbprail,nbargent,nbpioche,nbdef,nbrecu;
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
                nbargent.textProperty().bind(GestionJeu.getJeu().joueurCourantProperty().get().argentProperty().asString());
                nbprail.textProperty().bind(GestionJeu.getJeu().joueurCourantProperty().get().pointsRailsProperty().asString());
                nbdef.textProperty().bind(new SimpleStringProperty(""+GestionJeu.getJeu().joueurCourantProperty().get().defausseProperty().size()));
                nbpioche.textProperty().bind(new SimpleStringProperty(""+GestionJeu.getJeu().joueurCourantProperty().get().piocheProperty().size()));
                nbrecu.textProperty().bind(new SimpleStringProperty(""+GestionJeu.getJeu().joueurCourantProperty().get().cartesRecuesProperty().size()));
                
                cartesEnMain.getChildren().clear();
                for (Carte carte : newValue.mainProperty()) {

                    VueCarte vueCarte = new VueCarte(carte, new SimpleIntegerProperty(newValue.mainProperty().count(carte.getNom())));
                    if(!cartesEnMain.getChildren().contains(vueCarte)){
                        vueCarte.setOnMouseClicked(mouseEvent -> {
                            System.out.println("Carte de la main choisie");
                            newValue.uneCarteDeLaMainAEteChoisie(carte.getNom());

                        });
                        cartesEnMain.getChildren().add(vueCarte);
                    }
                }
            }
        });

        StringBinding sb = new StringBinding() {
            {
                bind(GestionJeu.getJeu().joueurCourantProperty());
            }

            @Override
            protected String computeValue() {
                return CouleursJoueurs.couleursBackgroundJoueur.get(GestionJeu.getJeu().joueurCourantProperty().get().getCouleur());
            }
            
        };
        styleProperty().bind(Bindings.concat("-fx-background-color: ", sb));
        
        instruction.textProperty().bind(GestionJeu.getJeu().instructionProperty());

        passer.setOnMouseClicked(actionPasserParDefaut);

        ListChangeListener<Carte> changeListenerMain = new ListChangeListener<>() {
            @Override
            public void onChanged(Change<? extends Carte> c) {
                System.out.println("La main a changé");
                c.next();
                if (c.wasRemoved()) {
                    System.out.println("Un ou plusieurs éléments ont été retirés de la main");
                    cartesEnMain.getChildren().clear();
                    for (Carte carte : GestionJeu.getJeu().joueurCourantProperty().get().mainProperty()) {

                        VueCarte vueCarte = new VueCarte(carte, new SimpleIntegerProperty(GestionJeu.getJeu().joueurCourantProperty().get().mainProperty().count(carte.getNom())));
                        if(!cartesEnMain.getChildren().contains(vueCarte)){
                            vueCarte.setOnMouseClicked(mouseEvent -> {
                                System.out.println("Carte de la main choisie");
                                GestionJeu.getJeu().joueurCourantProperty().get().uneCarteDeLaMainAEteChoisie(carte.getNom());
                            });
                            cartesEnMain.getChildren().add(vueCarte);
                        }

                    }
                }
                if (c.wasAdded()) {
                    System.out.println("Un ou plusieurs éléments ont été ajoutés de la main");
                    for (Carte carte : c.getAddedSubList()) {
                        VueCarte view = new VueCarte(carte, new SimpleIntegerProperty(GestionJeu.getJeu().joueurCourantProperty().get().mainProperty().count(carte.getNom())));
                        if (!cartesEnMain.getChildren().contains(view))
                            cartesEnMain.getChildren().add(view);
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
