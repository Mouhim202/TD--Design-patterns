package framework.filtre;

public class FiltreA implements IFiltre {
    @Override
    public int[] filter(int[] data) {
        System.out.println("FiltreA appliqué");
        int[] result = new int[data.length];
        for (int i = 0; i < data.length; i++)
            result[i] = data[i] + 10;
        return result;
    }
}