import java.util.ArrayList;

public class Inventario {

    // =========================
    // ATRIBUTOS
    // =========================

    private int capacidad;

    // Lista de ítems del inventario
    private ArrayList<String> items;

    // Lista de ítems disponibles
    private ArrayList<String> itemsDisponibles;

    // =========================
    // CONSTRUCTOR
    // =========================

    public Inventario(int capacidad) {

        this.capacidad = capacidad;

        this.items = new ArrayList<>();

        this.itemsDisponibles = new ArrayList<>();

        // Ítems disponibles
        itemsDisponibles.add("Poción de Vida");
        itemsDisponibles.add("Poción de Maná");
        itemsDisponibles.add("Pergamino");
        itemsDisponibles.add("Llave Antigua");
        itemsDisponibles.add("Cristal Mágico");
    }




    // =========================
    // GETTERS
    // =========================

    public ArrayList<String> getItemsDisponibles() {
        return itemsDisponibles;
    }





    // =========================
    // MÉTODOS
    // =========================

    // Agrega un ítem al inventario
    public void agregarItem(String item) {

        if (!itemsDisponibles.contains(item)) {
            System.out.println("Ese ítem no existe.");
            return;
        }

        if (items.size() >= capacidad) {
            System.out.println("El inventario está lleno.");
            return;
        }

        items.add(item);
        System.out.println(item + " fue agregado al inventario.");
    }


    
    // Muestra el inventario
    public String consultarInventario() {

        if (items.isEmpty()) {
            return "El inventario está vacío.";
        }

        return items.toString();
    }

}