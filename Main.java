import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Crear Guerrero");
            System.out.println("2. Crear Mago");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Ingrese el nombre del Guerrero: ");
                    String nombreGuerrero = teclado.nextLine();

                    Guerrero guerrero = new Guerrero(nombreGuerrero);

                    System.out.print("¿Desea crear una mascota? (si/no): ");
                    String respuesta = teclado.nextLine();

                    if (respuesta.equalsIgnoreCase("si")) {

                        System.out.print("Nombre de la mascota: ");
                        String nombreMascota = teclado.nextLine();

                        Mascota mascota = new Mascota(nombreMascota, 100);
                        guerrero.setMascota(mascota);

                    }

                    int opcionGuerrero;

                    do {

                        System.out.println("\n===== MENU GUERRERO =====");
                        System.out.println("1. Atacar");
                        System.out.println("2. Usar espada");
                        System.out.println("3. Gritar desafio");
                        System.out.println("4. Gritar guerra");
                        System.out.println("5. Ver informacion");
                        System.out.println("6. Usar mascota");
                        System.out.println("7. Volver");
                        System.out.print("Seleccione una opcion: ");

                        opcionGuerrero = teclado.nextInt();
                        teclado.nextLine();

                        switch (opcionGuerrero) {

                            case 1:
                                guerrero.atacar();
                                break;

                            case 2:
                                guerrero.usarEspada();
                                break;

                            case 3:
                                guerrero.GritarDesafio();
                                break;

                            case 4:
                                guerrero.GritarGuerra();
                                break;

                            case 5:
                                guerrero.mostrarInformacion();
                                break;

                            case 6:
                                guerrero.usarMascota();
                                break;

                            case 7:
                                System.out.println("Volviendo...");
                                break;

                            default:
                                System.out.println("Opcion invalida.");

                        }

                    } while (opcionGuerrero != 7);

                    break;

                case 2:

                    System.out.print("Ingrese el nombre del Mago: ");
                    String nombreMago = teclado.nextLine();

                    Mago mago = new Mago(nombreMago);

                    int opcionMago;

                    do {

                        System.out.println("\n===== MENU MAGO =====");
                        System.out.println("1. Atacar");
                        System.out.println("2. Recuperar mana");
                        System.out.println("3. Lanzar hechizo");
                        System.out.println("4. Invocar elemento");
                        System.out.println("5. Ver informacion");
                        System.out.println("6. Ver inventario");
                        System.out.println("7. Agregar item");
                        System.out.println("8. Usar objeto magico");
                        System.out.println("9. Reparar objeto magico");
                        System.out.println("10. Volver");
                        System.out.print("Seleccione una opcion: ");

                        opcionMago = teclado.nextInt();
                        teclado.nextLine();

                        switch (opcionMago) {

                            case 1:
                                mago.atacar();
                                break;

                            case 2:
                                mago.recuperarMana();
                                break;

                            case 3:

                                System.out.println("\n===== HECHIZOS =====");

                                for (int i = 0; i < mago.getHechizosConocidos().size(); i++) {
                                    System.out.println((i + 1) + ". " + mago.getHechizosConocidos().get(i));
                                }

                                System.out.print("Seleccione el numero del hechizo: ");
                                int opcionHechizo = teclado.nextInt();
                                teclado.nextLine();

                                if (opcionHechizo >= 1 && opcionHechizo <= mago.getHechizosConocidos().size()) {

                                    mago.lanzarHechizo(
                                            mago.getHechizosConocidos().get(opcionHechizo - 1));

                                } else {

                                    System.out.println("Opcion invalida.");

                                }

                                break;

                            case 4:

                                System.out.println("\n===== ELEMENTOS =====");

                                for (int i = 0; i < mago.getElementosDisponibles().size(); i++) {
                                    System.out.println((i + 1) + ". " + mago.getElementosDisponibles().get(i));
                                }

                                System.out.print("Seleccione el numero del elemento: ");
                                int opcionElemento = teclado.nextInt();
                                teclado.nextLine();

                                if (opcionElemento >= 1 && opcionElemento <= mago.getElementosDisponibles().size()) {

                                    mago.InvocarElemento(
                                            mago.getElementosDisponibles().get(opcionElemento - 1));

                                } else {

                                    System.out.println("Opcion invalida.");

                                }

                                break;
                                
                                
                              case 5:
                                mago.mostrarInformacion();
                                break;

                            case 6:
                                System.out.println(mago.getInventario().consultarInventario());
                                break;

                            case 7:

                                System.out.println("\n===== ITEMS DISPONIBLES =====");

                                for (int i = 0; i < mago.getInventario().getItemsDisponibles().size(); i++) {
                                    System.out.println((i + 1) + ". "
                                            + mago.getInventario().getItemsDisponibles().get(i));
                                }

                                System.out.print("Seleccione el numero del item: ");
                                int opcionItem = teclado.nextInt();
                                teclado.nextLine();

                                if (opcionItem >= 1
                                        && opcionItem <= mago.getInventario().getItemsDisponibles().size()) {

                                    mago.getInventario().agregarItem(
                                            mago.getInventario().getItemsDisponibles().get(opcionItem - 1));

                                } else {

                                    System.out.println("Opcion invalida.");

                                }

                                break;

                            case 8:

                                if (mago.getObjetosMagicos().isEmpty()) {

                                    System.out.println("No hay objetos mágicos.");

                                } else {

                                    mago.UsarObjetoMagico(
                                            mago.getObjetosMagicos().get(0));

                                }

                                break;

                            case 9:

                                if (mago.getObjetosMagicos().isEmpty()) {

                                    System.out.println("No hay objetos mágicos.");

                                } else {

                                    mago.getObjetosMagicos().get(0).reparar();

                                }

                                break;

                            case 10:
                                System.out.println("Volviendo...");
                                break;

                            default:
                                System.out.println("Opcion invalida.");

                        }

                    } while (opcionMago != 10);

                    break;

                case 3:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion invalida.");

            }

        } while (opcion != 3);

        teclado.close();

    }

}                              