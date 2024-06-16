package fr.umontpellier.iut.trainsJavaFX.vues;

import javafx.scene.image.ImageView;

public class VueCarteEnGrand extends ImageView {
    public void setVueCarte(VueCarte vueCarte) {
        setImage(vueCarte.getImageCarte().getImage());
    }
}