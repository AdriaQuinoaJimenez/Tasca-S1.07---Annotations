package nivell1.exercici1.model;

public class TreballadorOnline extends Treballador{
    private static final double INTERNET_PLAN = 35.99;

    public TreballadorOnline(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calcularSou(int workedHours){
        return (workedHours * hourlyRate) + INTERNET_PLAN;
    }
}
