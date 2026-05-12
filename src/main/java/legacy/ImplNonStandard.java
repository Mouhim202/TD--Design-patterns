package legacy;

public class ImplNonStandard {
    public int[] appliquerFiltre(String filterName, int[] data) {
        System.out.println("ImplNonStandard: " + filterName);
        int[] result = new int[data.length];
        for (int i = 0; i < data.length; i++)
            result[i] = data[i] - 5;
        return result;
    }
}