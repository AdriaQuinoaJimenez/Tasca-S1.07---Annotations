package nivell2.app;

import nivell2.model.JsonSerializer;
import nivell2.model.Person;

public class Main {
    public static void main(String[] args) {
        JsonSerializer.serialize(new Person("Adri", "Quiñoa", 26));
    }
}
