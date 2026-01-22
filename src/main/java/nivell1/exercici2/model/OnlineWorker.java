package nivell1.exercici2.model;

public class OnlineWorker extends Worker{
    private static final double INTERNET_PLAN = 35.99;

    public OnlineWorker(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calculateSalary(int workedHours){
        return (workedHours * hourlyRate) + INTERNET_PLAN;
    }

    @Deprecated
    public double calculateInternetPlan(int workedHours){
        double priceInternetPlan = 1.95;
        return (workedHours * priceInternetPlan);
    }
}
