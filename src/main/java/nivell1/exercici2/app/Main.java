package nivell1.exercici2.app;

import nivell1.exercici2.model.TreballadorOnline;
import nivell1.exercici2.model.TreballadorPresencial;

public class Main {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        TreballadorPresencial onsiteWorker = new TreballadorPresencial("Luis", "Martinez", 20.5);
        TreballadorOnline onlineWorker = new TreballadorOnline("Mario", "Martinez", 20.5);

        System.out.println("Benzina: " +  onsiteWorker.calcularBenzina(300));
        System.out.println("Internet price: " + onlineWorker.calculateInternetPlan(300));
    }
}
