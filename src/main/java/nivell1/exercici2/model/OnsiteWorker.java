package nivell1.exercici2.model;

public class OnsiteWorker extends Worker{
    private static final double GASOLINE = 70.95;

    public OnsiteWorker(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calculateSalary(int workedHours){
        return (workedHours * hourlyRate) + GASOLINE;
    }

    @Deprecated
    public double calculateGasoline(int workedHours){
        double gasolinePrice = 2.1;
        return (workedHours * gasolinePrice);
    }
}
