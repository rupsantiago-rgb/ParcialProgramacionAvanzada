public class Mascota {

    // =========================
    // ATRIBUTOS
    // =========================

    private String nombre;
    private int lealtad;

    // =========================
    // ASOCIACIONES
    // =========================

    // No tiene asociaciones propias en el UML

    // =========================
    // CONSTRUCTOR
    // =========================

    // Constructor de la clase Mascota
    public Mascota(String nombre, int lealtad) {
        this.nombre = nombre;
        this.lealtad = lealtad;
    }

    // =========================
    // GETTERS Y SETTERS
    // =========================

    // Devuelve el nivel de lealtad
    public int getLealtad() {
        return lealtad;
    }

    // Devuelve el nombre de la mascota
public String getNombre() {
    return nombre;
}
    // Modifica el nivel de lealtad
    public void setLealtad(int valor) {
        this.lealtad = valor;
    }

    // =========================
    // MÉTODOS
    // =========================

    // La mascota acompaña al Guerrero
    public void acompañar() {
        System.out.println(nombre + " está acompañando al Guerrero.");
    }

}
