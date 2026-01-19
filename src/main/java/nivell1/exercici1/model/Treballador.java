package nivell1.exercici1.model;

public class Treballador {
    private String name;
    private String surname;
    protected double hourlyRate;

    public Treballador(String name, String surname, double hourlyRate) {
        this.name = name;
        this.surname = surname;
        this.hourlyRate = hourlyRate;
    }

    public double calcularSou(int workedHours){
        double salary = (hourlyRate * workedHours);
        return salary;
    }
}
