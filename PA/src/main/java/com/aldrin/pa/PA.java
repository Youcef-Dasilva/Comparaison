package com.aldrin.pa;

import algorithms.HistogramComparator;
import algorithms.ImageComparator;
import algorithms.PixelBasedComparator;
import corepackage.ImageLoader;
import corepackage.ImageSaver; // Pour le débogage si tu veux sauvegarder des images transformées
import corepackage.MyImage;
import utils.ImageConverter; // Pour les conversions (ex: grayscale)

import java.io.IOException;
import java.util.Scanner;

public class PA {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Mini-projet PA : Application de Reconnaissance d'Images ---");
        System.out.println("Veuillez entrer le chemin de la première image (ex: images/image1.jpg) : ");
        String path1 = scanner.nextLine();

        System.out.println("Veuillez entrer le chemin de la seconde image (ex: images/image2.png) : ");
        String path2 = scanner.nextLine();

        MyImage image1 = null;
        MyImage image2 = null;

        try {
            System.out.println("\nChargement des images...");
            image1 = ImageLoader.loadImage(path1);
            image2 = ImageLoader.loadImage(path2);
            System.out.println("Image 1 chargée : " + image1.getWidth() + "x" + image1.getHeight());
            System.out.println("Image 2 chargée : " + image2.getWidth() + "x" + image2.getHeight());

            // --- Exemple de débogage : Sauvegarder une image convertie en niveaux de gris ---
            // Décommenter les lignes ci-dessous pour tester ImageConverter et ImageSaver
            // MyImage grayImage1 = ImageConverter.convertToGrayscale(image1);
            // ImageSaver.saveImage(grayImage1, "data/image1_grayscale.png", "png");
            // System.out.println("Image 1 convertie en niveaux de gris et sauvegardée sous 'data/image1_grayscale.png'.");
            // --------------------------------------------------------------------------------

            System.out.println("\n--- Résultats de Comparaison ---");

            // Comparateur basé sur les pixels (MAD)
            ImageComparator pixelComparator = new PixelBasedComparator();
            try {
                double diffPixels = pixelComparator.compare(image1, image2);
                System.out.printf("- %s : %.2f%%%n", pixelComparator.getName(), diffPixels);
            } catch (IllegalArgumentException e) {
                System.out.println("- " + pixelComparator.getName() + " : " + e.getMessage());
            }

            // Comparateur basé sur les histogrammes (Distance Euclidienne)
            ImageComparator histogramComparator = new HistogramComparator();
            try {
                double diffHistograms = histogramComparator.compare(image1, image2);
                // Interpréter la distance euclidienne : plus le chiffre est bas, plus c'est similaire
                // Note: Ce n'est pas un pourcentage, c'est une distance brute.
                // Tu pourrais la normaliser davantage si un pourcentage est requis.
                System.out.printf("- %s : %.2f (distance euclidienne des histogrammes)%n", histogramComparator.getName(), diffHistograms);
            } catch (IllegalArgumentException e) {
                System.out.println("- " + histogramComparator.getName() + " : " + e.getMessage());
            }

        } catch (IOException e) {
            System.err.println("Erreur : Impossible de charger une ou plusieurs images. Vérifiez les chemins et les permissions.");
            System.err.println("Détails : " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Une erreur inattendue est survenue : " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}