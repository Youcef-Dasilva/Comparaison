package algorithms;

import corepackage.MyImage;
import utils.ImageConverter; // Pour s'assurer qu'on travaille en niveaux de gris si désiré

/**
 * Implémentation d'un comparateur d'images basé sur la différence absolue moyenne des pixels (MAD).
 * Convertit les images en niveaux de gris avant la comparaison pour simplifier le calcul.
 * Retourne un pourcentage de différence (0% = identique, 100% = complètement différent).
 */
public class PixelBasedComparator implements ImageComparator {

    @Override
    public double compare(MyImage img1, MyImage img2) {
        // Vérifier si les images ont les mêmes dimensions
        if (img1.getWidth() != img2.getWidth() || img1.getHeight() != img2.getHeight()) {
            throw new IllegalArgumentException("Les images doivent avoir les mêmes dimensions pour la comparaison pixel par pixel.");
        }

        // Convertir les images en niveaux de gris pour une comparaison simplifiée
        MyImage grayImg1 = ImageConverter.convertToGrayscale(img1);
        MyImage grayImg2 = ImageConverter.convertToGrayscale(img2);

        long totalDifference = 0;
        int width = img1.getWidth();
        int height = img1.getHeight();
        int maxPixelValue = 255; // Pour les niveaux de gris (0-255)

        // Calculer la somme des différences absolues des valeurs de gris des pixels
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int grayValue1 = grayImg1.getGrayValue(x, y);
                int grayValue2 = grayImg2.getGrayValue(x, y);
                totalDifference += Math.abs(grayValue1 - grayValue2);
            }
        }

        // Normaliser la différence pour obtenir un pourcentage
        // La différence maximale possible est (nombre total de pixels) * (valeur max d'un pixel)
        double maxPossibleDifference = (double) width * height * maxPixelValue;
        
        // Si maxPossibleDifference est 0 (image 0x0 ou maxPixelValue 0), éviter la division par zéro
        if (maxPossibleDifference == 0) {
             return (totalDifference == 0) ? 0.0 : 100.0; // Si les images sont vides, elles sont identiques (0%)
        }

        return (totalDifference / maxPossibleDifference) * 100.0; // Retourne le pourcentage de différence
    }

    @Override
    public String getName() {
        return "Comparateur basé sur la Différence Absolue Moyenne (MAD) en niveaux de gris";
    }
}