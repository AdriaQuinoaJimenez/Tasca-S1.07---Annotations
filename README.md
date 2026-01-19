# S1.07 - Java Annotations i Reflection

**Descripció**:  
Aquest projecte aprofundeix en l'ús d'**Annotations** (anotacions) a Java per afegir metadades al codi i modificar-ne el comportament. S'exploren des d'anotacions estàndard del llenguatge fins a la creació d'anotacions personalitzades processades en temps d'execució mitjançant **Java Reflection**.

L'objectiu és entendre com funcionen internament frameworks com Spring o Hibernate, aprenent a separar la lògica de configuració de la lògica de negoci mitjançant metadades.

## 📌 Enunciat de l'exercici

El projecte es divideix en dos nivells de dificultat:

* **Nivell 1 (Annotations Bàsiques):** Ús d'anotacions integrades (`@Override`, `@Deprecated`) en una jerarquia de classes (`Treballador`) per garantir la correcta sobreescriptura de mètodes i la gestió de codi obsolet.
* **Nivell 2 (Custom Annotations & Reflection):** Creació de l'anotació pròpia `@JsonSerialize` i desenvolupament d'un serialitzador (`JsonSerializer`) que llegeix aquesta anotació en temps d'execució per convertir objectes Java a format JSON i guardar-los en disc sense conèixer la seva estructura prèviament.

## ✨ Funcionalitats

### Nivell 1
* **Càlcul de Sous Polimòrfic:** Sistema de classes (`Treballador`, `TreballadorOnline`, `TreballadorPresencial`) que calcula el sou de manera diferent segons el tipus de treballador, assegurat mitjançant `@Override`.
* **Gestió d'Obsolescència:** Marcatge de mètodes antics com a `@Deprecated` (càlcul de benzina/internet antic) i supressió d'advertències (`@SuppressWarnings`) al `Main`.

### Nivell 2
* **Serialització JSON Automàtica:**
    * Detecta automàticament si un objecte té l'anotació `@JsonSerialize`.
    * Llegeix el directori de destinació definit a l'anotació (per exemple, `directory = "."`).
    * **Introspecció (Reflection):** Accedeix dinàmicament als camps `private` de l'objecte sense necessitat de *getters*.
    * **Persistència:** Genera o afegeix (append) l'objecte serialitzat en un fitxer `SerializedObjects.json` amb format JSON vàlid.

## 🛠 Tecnologies
- **Llenguatge:** Java SE (Standard Edition)
- **Conceptes Clau:** Java Annotations, Java Reflection API (`java.lang.reflect`), File I/O (`java.io`).
- **IDE recomanat:** IntelliJ IDEA / Eclipse.

## 🚀 Instal·lació i Execució

### 1. Clonar el repositori
```bash
git clone [URL_DEL_TEU_REPOSITORI]