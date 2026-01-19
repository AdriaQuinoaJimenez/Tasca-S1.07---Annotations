package nivell1.exercici1.app;

import nivell1.exercici1.model.Treballador;
import nivell1.exercici1.model.TreballadorOnline;
import nivell1.exercici1.model.TreballadorPresencial;

public class Main {
    public static void main(String[] args) {
        Treballador simpleWorker = new Treballador("Adri", "Quiñoa", 20.5);
        TreballadorPresencial onsiteWorker = new TreballadorPresencial("Luis", "Martinez", 20.5);
        TreballadorOnline onlineWorker = new TreballadorOnline("Mario", "Martinez", 20.5);

        System.out.println("SIMPLE WORKER: " + simpleWorker.calcularSou(160));
        System.out.println("ON-SITE WORKER: " + onsiteWorker.calcularSou(160));
        System.out.println("ONLINE WORKER: " + onlineWorker.calcularSou(160));
    }
}