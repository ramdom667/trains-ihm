package fr.umontpellier.iut.trainsJavaFX.vues;

import java.io.IOException;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.mecanique.cartes.Carte;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;

/**
 * Cette classe permettra d'afficher en temps réel la réserve de cartes du jeu
 */
public class VueReserve extends GridPane {
    

    public VueReserve() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/reserve.fxml"));
            loader.setRoot(this);
            loader.setController(this);
            loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        // On part bien du principe qu'il y a 16 cartes en réserve
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Carte carte = GestionJeu.getJeu().getReserve().get(i*4+j);
                IntegerProperty nbCarte = new SimpleIntegerProperty();
                nbCarte.bind(GestionJeu.getJeu().getTaillesPilesReserveProperties().get(carte.getNom()));
                
                this.add(new VueCarte(carte, nbCarte), i*4, j);
            }
        }

        creerBindings();
    }

    public void creerBindings() {
        for (Node node : this.getChildren()) {
            VueCarte vueCarte = (VueCarte) node;
            vueCarte.disableProperty().bind(Bindings.when(vueCarte.nbCartePresenteProperty().lessThanOrEqualTo(0)).then(true).otherwise(false));
            vueCarte.setOnMouseClicked(e -> {
                GestionJeu.getJeu().uneCarteDeLaReserveEstAchetee(vueCarte.getCarte().getNom());
            });
        }
    }
}
