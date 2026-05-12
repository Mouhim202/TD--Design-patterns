package framework.filtre;

import legacy.ImplNonStandard;

public class FiltreAdapter implements IFiltre {
    private final ImplNonStandard adaptee;
    private final String filterName;

    public FiltreAdapter(ImplNonStandard adaptee, String filterName) {
        this.adaptee = adaptee;
        this.filterName = filterName;
    }

    @Override
    public int[] filter(int[] data) {
        return adaptee.appliquerFiltre(filterName, data);
    }
}