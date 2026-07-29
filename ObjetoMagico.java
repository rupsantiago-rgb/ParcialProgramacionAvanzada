public class ObjetoMagico {

    // =========================
    // ATRIBUTOS
    // =========================

    private String nombre;
    private String tipo;
    private int potencia;
    private int durabilidad;

    // =========================
    // CONSTRUCTOR
    // =========================

    public ObjetoMagico(String nombre, String tipo, int potencia, int durabilidad) {

        this.nombre = nombre;
        this.tipo = tipo;
        this.potencia = potencia;
        this.durabilidad = durabilidad;

    }

    // =========================
    // GETTERS
    // =========================

    public int getPotencia() {
        return potencia;
    }

    public String getTipo() {
        return tipo;
    }

    // =========================
    // MÉTODOS
    // =========================

    // Usa el objeto mágico
    public void usar() {

        if (durabilidad <= 0) {
            System.out.println(nombre + " está roto y no puede utilizarse.");
            return;
        }

        durabilidad--;

        System.out.println("\n===== OBJETO MAGICO =====");
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Potencia: " + potencia);
        System.out.println("Durabilidad restante: " + durabilidad);

    }

    // Repara el objeto mágico
    public void reparar() {

        durabilidad = 100;

        System.out.println(nombre + " fue reparado.");
        System.out.println("Durabilidad: " + durabilidad);

    }

}