package nivell1.exercici1.model;

public class OnsiteWorker extends  Worker {
    private static final double GASOLINE = 70.95;

    public OnsiteWorker(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calculateSalary(int workedHours){
        return (workedHours * hourlyRate) + GASOLINE;
    }
}
