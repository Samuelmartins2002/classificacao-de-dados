import java.util.ArrayList;

public class Serial extends Circuit {
    private ArrayList<Circuit> circuits = new ArrayList<>();

    public void add(Circuit c) {
        circuits.add(c);
    }

    @Override
    public double getResistance() {
        double total = 0;
        for (Circuit c : circuits) {
            total += c.getResistance();
        }
        return total;
    }
}
