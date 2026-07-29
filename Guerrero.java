public class Guerrero extends Personaje {

    // =========================
    // ATRIBUTOS
    // =========================

    private int fuerza;
    private int defensa;
    private int nivel;

    // =========================
    // ASOCIACIONES
    // =========================

    // Un Guerrero puede tener 0 o 1 Mascota
    private Mascota mascota;






    // =========================
    // CONSTRUCTOR
    // =========================

    public Guerrero(String nombre) {

        // Llama al constructor de Personaje
        super(nombre, 100);

        // Valores iniciales
        this.fuerza = 20;
        this.defensa = 15;
        this.nivel = 1;

        // Al principio no tiene mascota
        this.mascota = null;
    }





        // =========================
    // GETTERS Y SETTERS
    // =========================

    // Asigna una mascota al Guerrero
    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    // Devuelve la mascota del Guerrero
    public Mascota getMascota() {
        return mascota;
    }

    // Devuelve la fuerza
    public int getFuerza() {
        return fuerza;
    }

    // Devuelve la defensa
    public int getDefensa() {
        return defensa;
    }

    // Devuelve el nivel
    public int getNivel() {
        return nivel;
    }




    
        // =========================
    // MÉTODOS
    // =========================

    // Ataque con espada
    public void usarEspada() {

        int daño = fuerza + (nivel * 5);

        System.out.println(getNombre() + " usa su espada.");
        System.out.println("Daño causado: " + daño);
    }

    // Grito de desafío
    public void GritarDesafio() {

        defensa += 5;

        System.out.println(getNombre() + " grita un desafío.");
        System.out.println("Defensa aumentada a: " + defensa);
    }

    // Grito de guerra
    public void GritarGuerra() {

        fuerza += 5;

        System.out.println(getNombre() + " lanza un grito de guerra.");
        System.out.println("Fuerza aumentada a: " + fuerza);
    }

    // Usa la mascota
    public void usarMascota() {

        if (mascota != null) {
            mascota.acompañar();
        } else {
            System.out.println("El Guerrero no tiene mascota.");
        }
    }

    // Muestra la información del Guerrero
    public void mostrarInformacion() {

        System.out.println("\n===== INFORMACION DEL GUERRERO =====");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Salud: " + getSalud());
        System.out.println("Fuerza: " + fuerza);
        System.out.println("Defensa: " + defensa);
        System.out.println("Nivel: " + nivel);

        if (mascota != null) {
            System.out.println("Mascota: " + mascota.getNombre());
        } else {
            System.out.println("Mascota: No tiene");
        }
    }

}