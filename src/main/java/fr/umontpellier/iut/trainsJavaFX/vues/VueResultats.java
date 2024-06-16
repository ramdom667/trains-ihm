package fr.umontpellier.iut.trainsJavaFX.vues;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.IJoueur;
import fr.umontpellier.iut.trainsJavaFX.TrainsIHM;
import fr.umontpellier.iut.trainsJavaFX.mecanique.Jeu;
import fr.umontpellier.iut.trainsJavaFX.mecanique.Joueur;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;

public class VueResultats extends VBox {
    @FXML
    private ImageView quitter, rejouer;

    private TrainsIHM ihm;

    public VueResultats(TrainsIHM ihm) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/Resultat.fxml"));
            loader.setRoot(this);
            loader.setController(this);
            loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.ihm = ihm;
        createBindings();
    }

    public void createBindings(){
        this.setSpacing(40);
        Comparator<IJoueur> comparator = new Comparator<IJoueur>() {
            @Override
            public int compare(IJoueur o1, IJoueur o2) {
                if(o1.getScoreTotal()>o2.getScoreTotal()){
                    return 1;
                } else if (o2.getScoreTotal()>o1.getScoreTotal()) {
                    return -1;
                }
                return 0;
            }
        };
        TreeSet<IJoueur> feur = new TreeSet<>(comparator);
        feur.addAll(GestionJeu.getJeu().getJoueurs());
        int o=0;
        IJoueur celuiplushaut=feur.iterator().next();
        for(IJoueur j:feur){
            if(!celuiplushaut.equals(j)) {
                if (celuiplushaut.getScoreTotal() == j.getScoreTotal()) {
                    Label rang = new Label("" + o);
                    Label l= new Label(j.getNom());
                    HBox h = new HBox(rang,l);
                    this.getChildren().add(h);
                }
                else {
                    Label rang = new Label(""+o++);
                    Label l= new Label(j.getNom());
                    HBox h = new HBox(rang,l);
                    this.getChildren().add(h);
                }
            }
            else {
                Label rang = new Label(""+o++);
                Label l= new Label(j.getNom());
                HBox h = new HBox(rang,l);
                this.getChildren().add(h);
            }
            celuiplushaut=j;
        }
        this.visibleProperty().bind(Bindings.when(GestionJeu.getJeu().finDePartieProperty()).then(new SimpleBooleanProperty(true)).otherwise(new SimpleBooleanProperty(false)));

        quitter.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> {
            ihm.arreterJeu();
        });
        rejouer.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> {
            ihm.debuterJeu();
        });
    }

}
