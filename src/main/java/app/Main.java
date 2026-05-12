package app;

import framework.ImageProcessor;
import framework.filtre.IFiltre;
import framework.compression.CompresseurAbstrait;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int[] image = {100, 120, 80, 200, 60};
        ImageProcessor processor = new ImageProcessor();

        //Choix du filtre
        System.out.print("Classe de filtre  ");
        String filtreClass = scanner.nextLine().trim();
        IFiltre filtre = (IFiltre) Class.forName(filtreClass).getDeclaredConstructor().newInstance();
        processor.setFiltre(filtre);

        //Choix du compresseur
        System.out.print("Classe de compresseur");
        String compClass = scanner.nextLine().trim();
        CompresseurAbstrait comp = (CompresseurAbstrait) Class.forName(compClass).getDeclaredConstructor().newInstance();
        processor.setCompresseur(comp);

        // Traitements
        System.out.println("\nImage originale : " + Arrays.toString(image));
        int[] filtered = processor.filter(image);
        System.out.println("Après filtrage  : " + Arrays.toString(filtered));
        int[] compressed = processor.compresser(filtered);
        System.out.println("Après compression : " + Arrays.toString(compressed));
    }
}