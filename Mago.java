import java.util.ArrayList;

public class Mago extends Personaje {

    // =========================
    // ATRIBUTOS
    // =========================

    private int mana;
    private int inteligencia;
    private ArrayList<String> hechizosConocidos;
    private int nivel;




    // =========================
    // ASOCIACIONES
    // =========================

    // Un Mago tiene un Inventario
    private Inventario inventario;

    // Un Mago puede tener 0 o muchos Objetos Mágicos
    private ArrayList<ObjetoMagico> objetosMagicos;

    // Lista de elementos que el Mago puede invocar
    private ArrayList<String> elementosDisponibles;





    // =========================
    // CONSTRUCTOR
    // =========================

    public Mago(String nombre) {

        // Llama al constructor de Personaje
        super(nombre, 80);

        // Valores iniciales
        this.mana = 100;
        this.inteligencia = 25;
        this.nivel = 1;

        // Crear lista de hechizos
        this.hechizosConocidos = new ArrayList<>();

        hechizosConocidos.add("Bola de Fuego");
        hechizosConocidos.add("Bola de Hielo");
        hechizosConocidos.add("Onda Expansiva");

        // Crear lista de elementos
        this.elementosDisponibles = new ArrayList<>();

        elementosDisponibles.add("Fuego");
        elementosDisponibles.add("Agua");
        elementosDisponibles.add("Tierra");
        elementosDisponibles.add("Aire");

        // Crear inventario
        this.inventario = new Inventario(5);

        // Crear lista de objetos mágicos
        this.objetosMagicos = new ArrayList<>();

        // Crear un objeto mágico inicial
        ObjetoMagico baston =
                new ObjetoMagico("Bastón Arcano", "Bastón", 20, 100);

        objetosMagicos.add(baston);
    }





        // =========================
       // GETTERS Y SETTERS
       // =========================

    // Devuelve el inventario del Mago
    public Inventario getInventario() {
        return inventario;
    }

    // Devuelve la lista de objetos mágicos
    public ArrayList<ObjetoMagico> getObjetosMagicos() {
        return objetosMagicos;
    }

    // Devuelve la lista de hechizos conocidos
    public ArrayList<String> getHechizosConocidos() {
        return hechizosConocidos;
    }

    // Devuelve la lista de elementos disponibles
    public ArrayList<String> getElementosDisponibles() {
        return elementosDisponibles;
    }

    // Devuelve el maná actual
    public int getMana() {
        return mana;
    }





        // =========================
        // MÉTODOS
        // =========================

    // Recupera maná
    public void recuperarMana() {

        mana += 20;

        if (mana > 100) {
            mana = 100;
        }

        System.out.println(getNombre() + " recuperó maná.");
        System.out.println("Maná actual: " + mana);
    }

    // Lanza un hechizo
    public void lanzarHechizo(String hechizo) {

        if (!hechizosConocidos.contains(hechizo)) {
            System.out.println("El hechizo no existe.");
            return;
        }

        if (mana < 20) {
            System.out.println("No hay suficiente maná.");
            return;
        }

        mana -= 20;

        System.out.println(getNombre() + " lanzó " + hechizo + ".");
        System.out.println("Maná restante: " + mana);
    }

    // Invoca un elemento
    public void InvocarElemento(String elemento) {

        if (!elementosDisponibles.contains(elemento)) {
            System.out.println("Ese elemento no existe.");
            return;
        }

        if (mana < 10) {
            System.out.println("No hay suficiente maná.");
            return;
        }

        mana -= 10;

        System.out.println(getNombre() + " invocó el elemento " + elemento + ".");
        System.out.println("Maná restante: " + mana);
    }

    // Usa un objeto mágico
    public void UsarObjetoMagico(ObjetoMagico objeto) {
        objeto.usar();
    }

    // Muestra la información del Mago
    public void mostrarInformacion() {

        System.out.println("\n===== INFORMACION DEL MAGO =====");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Salud: " + getSalud());
        System.out.println("Maná: " + mana);
        System.out.println("Inteligencia: " + inteligencia);
        System.out.println("Nivel: " + nivel);
        System.out.println("Hechizos conocidos: " + hechizosConocidos.size());
        System.out.println("Objetos mágicos: " + objetosMagicos.size());
    }

}