package framework.compression;

public abstract class CompresseurAbstrait {

    public final int[] compresser(int[] data) {
        System.out.println("Début compression");
        int[] etape1 = etape1(data);
        int[] etape2 = etape2(etape1);
        System.out.println("Fin compression");
        return etape2;
    }

    protected abstract int[] etape1(int[] data);
    protected abstract int[] etape2(int[] data);
}