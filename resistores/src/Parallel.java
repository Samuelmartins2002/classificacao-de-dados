import java.util.ArrayList;

public class Parallel extends Circuit {
    private ArrayList<Circuit> circuits = new ArrayList<>();

    public void add(Circuit c) {
        circuits.add(c);
    }

    @Override
    public double getResistance() {
        double somaInversa = 0;
        for (Circuit c : circuits) {
            somaInversa += 1.0 / c.getResistance();
        }
        return 1.0 / somaInversa;
    }
}
