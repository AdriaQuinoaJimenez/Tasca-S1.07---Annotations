package nivell1.exercici2.app;

import nivell1.exercici2.model.OnlineWorker;
import nivell1.exercici2.model.OnsiteWorker;

public class Main {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        OnsiteWorker onsiteWorker = new OnsiteWorker("Luis", "Martinez", 20.5);
        OnlineWorker onlineWorker = new OnlineWorker("Mario", "Martinez", 20.5);

        System.out.println("Benzina: " +  onsiteWorker.calculateSalary(300));
        System.out.println("Internet price: " + onlineWorker.calculateInternetPlan(300));
    }
}
