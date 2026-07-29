public class Personaje {

    // =========================
    // ATRIBUTOS
    // =========================

    private String nombre;
    private int salud;

    // =========================
    // CONSTRUCTOR
    // =========================

    // Constructor de la clase Personaje
    public Personaje(String nombre, int salud) {
        this.nombre = nombre;
        this.salud = salud;
    }

    // =========================
    // GETTERS Y SETTERS
    // =========================

    // Devuelve el nombre del personaje
    public String getNombre() {
        return nombre;
    }

    // Modifica el nombre del personaje
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Devuelve la salud del personaje
    public int getSalud() {
        return salud;
    }

    // Modifica la salud del personaje
    public void setSalud(int salud) {
        this.salud = salud;
    }

    // =========================
    // MÉTODOS
    // =========================

    // Ataque básico del personaje
    public void atacar() {
        System.out.println(nombre + " realiza un ataque básico.");
    }

}