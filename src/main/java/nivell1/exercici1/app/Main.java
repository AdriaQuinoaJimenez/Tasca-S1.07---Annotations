package nivell1.exercici1.app;

import nivell1.exercici1.model.OnlineWorker;
import nivell1.exercici1.model.OnsiteWorker;
import nivell1.exercici1.model.Worker;

public class Main {
    public static void main(String[] args) {
        Worker simpleWorker = new Worker("Adri", "Quiñoa", 20.5);
        OnsiteWorker onsiteWorker = new OnsiteWorker("Luis", "Martinez", 20.5);
        OnlineWorker onlineWorker = new OnlineWorker("Mario", "Martinez", 20.5);

        System.out.println("SIMPLE WORKER: " + simpleWorker.calculateSalary(160));
        System.out.println("ON-SITE WORKER: " + onsiteWorker.calculateSalary(160));
        System.out.println("ONLINE WORKER: " + onlineWorker.calculateSalary(160));
    }
}