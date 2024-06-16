package fr.umontpellier.iut.trainsJavaFX.vues;

import java.io.IOException;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.IJoueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.TypeCarte;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class VueChoix extends VBox {
    @FXML
    private HBox choix;
    private StringProperty nomCarte;

    public VueChoix() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/choixCartes.fxml"));
            loader.setRoot(this);
            loader.setController(this);
            loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        nomCarte = new SimpleStringProperty();

        createBindings();
    }

    public void setCarte(Carte c) {
        nomCarte.set(c.getNom());
    }

    public void createBindings() {
        GestionJeu.getJeu().joueurCourantProperty().addListener(new ChangeListener<>() {

            @Override
            public void changed(ObservableValue<? extends IJoueur> objectChanged, IJoueur oldValue, IJoueur newValue) {
                GestionJeu.getJeu().joueurCourantProperty().get().cartesAChoisir().addListener(new ListChangeListener<>() {

                    @Override
                    public void onChanged(Change<? extends Carte> c) {
                        if (!GestionJeu.getJeu().joueurCourantProperty().get().cartesAChoisir().isEmpty()) {
                            for (Carte carte : GestionJeu.getJeu().joueurCourantProperty().get().cartesAChoisir()) {
                                VueCarte view = new VueCarte(carte, new SimpleIntegerProperty(GestionJeu.getJeu().joueurCourantProperty().get().cartesAChoisir().count(carte.getNom())));
                                if (!choix.getChildren().contains(view))
                                    choix.getChildren().add(view);
                                    view.setOnMouseClicked(e -> {
                                        GestionJeu.getJeu().uneCarteAChoisirChoisie(view.getCarte().getNom());
                                    });
                            }
                            setVisible(true);
                        } else 
                            setVisible(false);
                        
                    }
                    
                });
            }
            
        });
        
        nomCarte.addListener(new ChangeListener<>() {

            @Override
            public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2) {
                if (nomCarte.get().equals("Remorquage")) {
                    if (!GestionJeu.getJeu().joueurCourantProperty().get().defausseProperty().isEmpty()) {
                        choix.getChildren().clear();
                        for (Carte carte : GestionJeu.getJeu().joueurCourantProperty().get().defausseProperty()) {
                            if (carte.getTypes().contains(TypeCarte.TRAIN)) {
                                VueCarte vueCarte = new VueCarte(carte, new SimpleIntegerProperty(GestionJeu.getJeu().joueurCourantProperty().get().defausseProperty().count(carte.getNom())));
                                vueCarte.setPrefSize(vueCarte.getPrefWidth()*1.5, vueCarte.getPrefHeight()*1.5);
                                vueCarte.setPreviewable(false);
                                if(!choix.getChildren().contains(vueCarte)){
                                    vueCarte.setOnMouseClicked(mouseEvent -> {
                                        System.out.println("Carte de la défausse choisie");
                                        GestionJeu.getJeu().uneCarteAChoisirChoisie(carte.getNom());
                                    });
                                    choix.getChildren().add(vueCarte);
                                }
                            }
                        }
                    }
                } 
                else if (nomCarte.get().equals("Parc d'attractions") || nomCarte.get().equals("Échangeur")) {
                    if (!GestionJeu.getJeu().joueurCourantProperty().get().cartesEnJeuProperty().isEmpty()) {
                        choix.getChildren().clear();
                        for (Carte carte : GestionJeu.getJeu().joueurCourantProperty().get().cartesEnJeuProperty()) {
                            if (carte.getTypes().contains(TypeCarte.TRAIN)) {
                                VueCarte vueCarte = new VueCarte(carte, new SimpleIntegerProperty(GestionJeu.getJeu().joueurCourantProperty().get().cartesEnJeuProperty().count(carte.getNom())));
                                vueCarte.setPrefSize(vueCarte.getPrefWidth()*1.5, vueCarte.getPrefHeight()*1.5);
                                vueCarte.setPreviewable(false);
                                if(!choix.getChildren().contains(vueCarte)){
                                    vueCarte.setOnMouseClicked(mouseEvent -> {
                                        System.out.println("Carte de la défausse choisie");
                                        GestionJeu.getJeu().uneCarteAChoisirChoisie(carte.getNom());
                                    });
                                    choix.getChildren().add(vueCarte);
                                }
                            }
                        }
                    }
                }// Il manque le cas de Centre de Renseignement, Horaires Estivaux, Centre de Contrôle et Feu de Signalisation que je n'ai pas réussi à faire (ceux d'aux dessus ne foncitonnent que partiellement ne plus)
            }
            
        });

    }
}
