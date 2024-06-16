package fr.umontpellier.iut.trainsJavaFX.vues;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.IJoueur;
import fr.umontpellier.iut.trainsJavaFX.TrainsIHM;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class VueResultats extends Stage {
    @FXML
    private ImageView quitter, rejouer;
    private VBox root;

    private TrainsIHM ihm;

    public VueResultats(TrainsIHM ihm) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/Resultat.fxml"));
            root = new VBox();
            loader.setRoot(root);
            loader.setController(this);
            loader.load();
            setScene(new Scene(root));
            hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.ihm = ihm;
        this.setAlwaysOnTop(true);
        this.setResizable(false);
        createBindings();
    }

    public void createBindings(){
        GestionJeu.getJeu().finDePartieProperty().addListener(new ChangeListener<>() {

            @Override
            public void changed(ObservableValue<? extends Boolean> changed, Boolean oldValue, Boolean newValue) {
                if (newValue) {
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
                    ArrayList<IJoueur> feur = new ArrayList<>(GestionJeu.getJeu().getJoueurs());
                    feur.sort(comparator);
                    int o=1;
                    IJoueur justeAuDessus=feur.iterator().next();
                    for (IJoueur joueur : feur) {
                        System.out.println(joueur.getNom());
                    }
                    System.out.println("Je m'apprête à rajouter mes HBox de fou");
                    for(IJoueur j:feur){
                        if(!justeAuDessus.equals(j)) {
                            System.out.println("Je ne suis pas égal");
                            if (justeAuDessus.getScoreTotal() == j.getScoreTotal()) {
                                Label rang = new Label("" + o);
                                Label l= new Label(j.getNom());
                                HBox h = new HBox(rang,l);
                                h.setSpacing(5);
                                root.getChildren().add(h);
                            }
                            else {
                                o++;
                                Label rang = new Label("" + o);
                                Label l= new Label(j.getNom());
                                HBox h = new HBox(rang,l);
                                h.setSpacing(5);
                                root.getChildren().add(h);
                            }
                        }
                        else {
                            System.out.println("Je suis égal");
                            Label rang = new Label(""+o);
                            Label l= new Label(j.getNom());
                            HBox h = new HBox(rang,l);
                            h.setSpacing(5);
                            root.getChildren().add(h);
                        }
                        justeAuDessus=j;
                    }
                    show();
                    GestionJeu.getVueDuJeu().setDisable(true);
                }
            }
            
        });
        root.setSpacing(40);

        quitter.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> {
            ihm.arreterJeu();
        });
        rejouer.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> {
            ihm.debuterJeu();
        });
    }

}
