package framework;

import framework.filtre.IFiltre;
import framework.compression.CompresseurAbstrait;

public class ImageProcessor {
    private IFiltre filtre;
    private CompresseurAbstrait compresseur;

    public void setFiltre(IFiltre filtre) {
        this.filtre = filtre;
    }

    public void setCompresseur(CompresseurAbstrait compresseur) {
        this.compresseur = compresseur;
    }

    public int[] filter(int[] data) {
        if (filtre == null) throw new IllegalStateException("Aucun filtre défini");
        return filtre.filter(data);
    }

    public int[] compresser(int[] data) {
        if (compresseur == null) throw new IllegalStateException("Aucun compresseur défini");
        return compresseur.compresser(data);
    }
}