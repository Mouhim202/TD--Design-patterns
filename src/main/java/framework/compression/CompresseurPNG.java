package framework.compression;

public class CompresseurPNG extends CompresseurAbstrait {
    @Override
    protected int[] etape1(int[] data) {
        System.out.println("PNG etape1: filtrage prédictif");
        return data;
    }
    @Override
    protected int[] etape2(int[] data) {
        System.out.println("PNG etape2: compression DEFLATE");
        return data;
    }
}