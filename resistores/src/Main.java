public class Main {
    public static void main(String[] args) {
        Serial serie1 = new Serial();
        serie1.add(new Resistor(300));
        serie1.add(new Resistor(500));
        serie1.add(new Resistor(1200));

        System.out.println("Resistência equivalente (Série): " + serie1.getResistance() + " Ohms");

        Parallel paralelo1 = new Parallel();
        paralelo1.add(new Resistor(50));
        paralelo1.add(new Resistor(100));
        paralelo1.add(new Resistor(300));

        System.out.println("Resistência equivalente (Paralelo): " + paralelo1.getResistance() + " Ohms");

        Parallel paralelo2 = new Parallel();
        paralelo2.add(new Resistor(100));
        paralelo2.add(serie1); 

        System.out.println("Resistência equivalente (Paralelo + Série): " + paralelo2.getResistance() + " Ohms");
    }
}
