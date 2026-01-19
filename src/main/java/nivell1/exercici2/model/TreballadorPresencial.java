package nivell1.exercici2.model;

public class TreballadorPresencial extends Treballador {
    private static double benzina = 70.95;

    public TreballadorPresencial(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calcularSou(int workedHours){
        return (workedHours * hourlyRate) + benzina;
    }

    @Deprecated
    public double calcularBenzina(int workedHours){
        double gasolinePrice = 2.1;
        return (workedHours * gasolinePrice);
    }
}
