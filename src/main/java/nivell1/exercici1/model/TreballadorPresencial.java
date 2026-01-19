package nivell1.exercici1.model;

public class TreballadorPresencial extends Treballador{
    private static double BENZINA = 70.95;

    public TreballadorPresencial(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calcularSou(int workedHours){
        return (workedHours * hourlyRate) + BENZINA;
    }
}
