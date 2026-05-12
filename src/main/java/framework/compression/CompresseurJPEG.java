package framework.compression;

public class CompresseurJPEG extends CompresseurAbstrait {
    @Override
    protected int[] etape1(int[] data) {
        System.out.println("JPEG etape1: quantification");
        return data;
    }
    @Override
    protected int[] etape2(int[] data) {
        System.out.println("JPEG etape2: encodage Huffman");
        return data;
    }
}