package fr.umontpellier.iut.trainsJavaFX.vues;

import java.io.IOException;

import fr.umontpellier.iut.trainsJavaFX.GestionJeu;
import fr.umontpellier.iut.trainsJavaFX.IJoueur;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class VueAutreJoueurUnique extends HBox {
    @FXML
    private Circle circle;
    @FXML
    private Label pointVictoire, nbJetonsRail, nomJoueur;
    private IJoueur joueur;
    private BooleanProperty actif;

    public VueAutreJoueurUnique(IJoueur joueur) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/autreJoueurUnique.fxml"));
            loader.setRoot(this);
            loader.setController(this);
            loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }

        this.joueur = joueur;
        switch (joueur.getCouleur()) {
            case BLEU:
                circle.setFill(Color.BLUE);
                break;
            case JAUNE:
                circle.setFill(Color.YELLOW);
                break;
            case ROUGE:
                circle.setFill(Color.RED);
                break;
            case VERT:
                circle.setFill(Color.GREEN);
                break;
            default:
                circle.setFill(Color.BLACK);
                break;
        }
        nomJoueur.setText(joueur.getNom());
        actif = new SimpleBooleanProperty();
        
        createBindings();
    }

    public void createBindings() {
        circle.radiusProperty().bind(this.heightProperty().divide(2).subtract(25));
        circle.strokeWidthProperty().bind(Bindings.when(actif).then(5).otherwise(0));
        actif.bind(GestionJeu.getJeu().joueurCourantProperty().isEqualTo(joueur));
        StringBinding sb = new StringBinding() {
            {
                bind(GestionJeu.getJeu().joueurCourantProperty());
            }

            @Override
            protected String computeValue() {
                if (actif.get())
                    return CouleursJoueurs.couleursBackgroundJoueur.get(GestionJeu.getJeu().joueurCourantProperty().get().getCouleur());
                else
                    return Color.TRANSPARENT.toString();
            }
            
        };
        styleProperty().bind(Bindings.concat("-fx-background-color: ", sb));
        pointVictoire.textProperty().bind(joueur.scoreProperty().asString());
        nbJetonsRail.textProperty().bind(joueur.nbJetonsRailsProperty().asString());
    }
}
