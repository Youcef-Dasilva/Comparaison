package algorithms;

import corepackage.MyImage;
import utils.ImageConverter;
import utils.MathUtils;

/**
 * Implémentation d'un comparateur d'images basé sur la comparaison d'histogrammes.
 * Convertit les images en niveaux de gris et compare leurs histogrammes
 * en utilisant la distance euclidienne.
 * Retourne une valeur de "distance" entre les histogrammes. Une valeur plus faible
 * indique une plus grande similarité.
 */
public class HistogramComparator implements ImageComparator {

    /**
     * Calcule l'histogramme des niveaux de gris pour une image donnée.
     * L'histogramme est un tableau où chaque index représente un niveau de gris (0-255)
     * et la valeur à cet index est le nombre de pixels ayant ce niveau de gris.
     *
     * @param image L'image MyImage pour laquelle calculer l'histogramme.
     * @return Un tableau d'entiers représentant l'histogramme des niveaux de gris.
     */
    private int[] calculateGrayscaleHistogram(MyImage image) {
        int[] histogram = new int[256]; // 256 niveaux de gris (0 à 255)

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int grayValue = image.getGrayValue(x, y);
                if (grayValue >= 0 && grayValue <= 255) { // S'assurer que la valeur est dans la plage
                    histogram[grayValue]++;
                }
            }
        }
        return histogram;
    }

    @Override
    public double compare(MyImage img1, MyImage img2) {
        // Vérifier si les images ont les mêmes dimensions pour un sens logique,
        // même si la comparaison d'histogrammes est moins sensible à la position.
        // Si les dimensions sont très différentes, les histogrammes pourraient être très différents.
        // Pour ce projet, nous allons exiger les mêmes dimensions pour des comparaisons "significatives".
        if (img1.getWidth() != img2.getWidth() || img1.getHeight() != img2.getHeight()) {
            throw new IllegalArgumentException("Les images doivent avoir les mêmes dimensions pour une comparaison d'histogrammes significative.");
        }

        // Convertir les images en niveaux de gris (si elles ne le sont pas déjà)
        MyImage grayImg1 = ImageConverter.convertToGrayscale(img1);
        MyImage grayImg2 = ImageConverter.convertToGrayscale(img2);
        
        // Calculer les histogrammes
        int[] hist1 = calculateGrayscaleHistogram(grayImg1);
        int[] hist2 = calculateGrayscaleHistogram(grayImg2);

        // Comparer les histogrammes en utilisant la distance euclidienne
        // Une distance plus petite signifie une plus grande similarité.
        // La distance est brute ici, tu pourrais la normaliser davantage si tu veux un score entre 0 et 100.
        return MathUtils.euclideanDistance(hist1, hist2);
    }

    @Override
    public String getName() {
        return "Comparateur basé sur la distance euclidienne des histogrammes en niveaux de gris";
    }
}
