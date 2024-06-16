package fr.umontpellier.iut.trainsJavaFX.vues;

import fr.umontpellier.iut.trainsJavaFX.mecanique.ColorJoueur;
import fr.umontpellier.iut.trainsJavaFX.mecanique.plateau.Plateau;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Cette classe correspond à une nouvelle fenêtre permettant de choisir le nombre et les noms des joueurs de la partie.
 * <p>
 * Sa présentation graphique peut automatiquement être actualisée chaque fois que le nombre de joueurs change.
 * Lorsque l'utilisateur a fini de saisir les noms de joueurs, il demandera à démarrer la partie.
 */
public class VueChoixJoueurs extends Stage {

    @FXML
    private ComboBox<String> plateau;

    @FXML
    private Button debuter;

    @FXML
    private VBox listeJoueurs;

    @FXML
    private Slider nbJoueurs;

    private final ObservableList<String> nomsJoueurs;

    public VueChoixJoueurs() {
        GridPane gridPane = new GridPane();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/choixJoueur.fxml"));
            loader.setRoot(gridPane);
            loader.setController(this);
            loader.load();
            setScene(new Scene(gridPane));
        } catch (IOException e) {
            e.printStackTrace();
        }
        setResizable(false);
        gridPane.setStyle("-fx-background-image: url(\"images/icons/Trains.jpg\") ");
        nomsJoueurs = FXCollections.observableArrayList();
        plateau.getItems().addAll(Plateau.OSAKA.getNomVille(), Plateau.TOKYO.getNomVille());
        plateau.getSelectionModel().selectFirst();

        creerListener();

        nbJoueurs.setValue(2);
    }

    public void creerListener(){
        nbJoueurs.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number oldValue, Number newValue) {
                listeJoueurs.getChildren().clear();
                for(int i=0 ;i<nbJoueurs.getValue(); i++){
                    Label l=new Label("Joueur "+(i+1));
                    l.setStyle("-fx-background-color: "+ ColorJoueur.values()[i]);
                    TextField t= new TextField();
                    HBox h = new HBox(l,t);
                    h.setAlignment(Pos.CENTER);
                    listeJoueurs.setSpacing(20);
                    listeJoueurs.getChildren().add(h);
                }
            }
        });

        debuter.setOnAction(event ->{
            setListeDesNomsDeJoueurs();
        });

    }

    public List<String> getNomsJoueurs() {
        return nomsJoueurs;
    }

    /**
     * Définit l'action à exécuter lorsque la liste des participants est correctement initialisée
     */
    public void setNomsDesJoueursDefinisListener(ListChangeListener<String> quandLesNomsDesJoueursSontDefinis) {
        nomsJoueurs.addListener(quandLesNomsDesJoueursSontDefinis);
    }

    /**
     * Vérifie que tous les noms des participants sont renseignés
     * et affecte la liste définitive des participants
     */
    protected void setListeDesNomsDeJoueurs() {
        ArrayList<String> tempNamesList = new ArrayList<>();
        for (int i = 1; i <= getNombreDeJoueurs() ; i++) {
            String name = getJoueurParNumero(i);
            if (name == null || name.equals("")) {
                tempNamesList.clear();
                break;
            }
            else
                tempNamesList.add(name);
        }
        if (!tempNamesList.isEmpty()) {
            hide();
            nomsJoueurs.clear();
            nomsJoueurs.addAll(tempNamesList);
        }
    }

    /**
     * Retourne le nombre de participants à la partie que l'utilisateur a renseigné
     */
    protected int getNombreDeJoueurs() {
        return (int) nbJoueurs.getValue();
    }

    /**
     * Retourne le nom que l'utilisateur a renseigné pour le ième participant à la partie
     * @param playerNumber : le numéro du participant
     */
    protected String getJoueurParNumero(int playerNumber) {
        return ((TextField)((HBox) listeJoueurs.getChildren().get(playerNumber-1)).getChildren().get(1)).getText();
    }

    public Plateau getPlateau() {
        return Plateau.valueOf(plateau.getValue().toUpperCase());
    }
}
