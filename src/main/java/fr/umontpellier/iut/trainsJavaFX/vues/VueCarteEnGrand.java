package fr.umontpellier.iut.trainsJavaFX.vues;

import javafx.scene.image.ImageView;

public class VueCarteEnGrand extends ImageView {
    private VueCarte vueCarte;

    public void setVueCarte(VueCarte vueCarte) {
        this.vueCarte = vueCarte;
        setImage(vueCarte.getImageCarte().getImage());
    }
}