import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class DemoVeterinaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<PacienteMascota> mascotas = new ArrayList<>();
        int contadorC = 0;
        int contadorF = 0;
        int contadorE = 0;
        do {
            System.out.print("Nombre de la mascota: ");
            String nombreMascota = sc.nextLine();
            System.out.print("Nombre del dueño: ");
            String nombreDueño = sc.nextLine();
            System.out.print("Peso ideal: ");
            int peso = sc.nextInt();
            sc.nextLine();
            //
            System.out.println("Seleccione especie:");
            System.out.println("1. CANINO");
            System.out.println("2. FELINO");
            System.out.println("3. EXOTICO");
            int opcion = sc.nextInt();
            sc.nextLine();

            Especie especie = null;
            LocalDate fechaVacuna = null;

            switch (opcion) {
                case 1:
                    especie = Especie.CANINO;
                    fechaVacuna = LocalDate.of(2026, 4, 15);
                    contadorC++;
                    break;
                case 2:
                    especie = Especie.FELINO;
                    fechaVacuna = LocalDate.of(2026, 5, 10);
                    contadorF++;
                    break;
                case 3:
                    especie = Especie.EXOTICO;
                    fechaVacuna = LocalDate.of(2026, 6, 5);
                    contadorE++;
                    break;
                default:
                    System.out.println("Opción inválida, intente nuevamente.");
                    continue;
            }

            PacienteMascota mascota = new PacienteMascota(
                    nombreMascota, especie, peso, nombreDueño, fechaVacuna);
            mascotas.add(mascota);

            System.out.println("Mascota registrada correctamente.");

        } while (contadorC < 1 || contadorF < 1 || contadorE < 1);

        int opcionMenu;

        do {
            System.out.println("\n MENU");
            System.out.println("1. Listar pacientes");
            System.out.println("2. Días para vacuna");
            System.out.println("3. Actualizar nombre red");
            System.out.println("4. Salir");
            opcionMenu = sc.nextInt();

            switch (opcionMenu) {
                case 1:
                    System.out.println("\n LISTA DE PACIENTES");
                    for (PacienteMascota m : mascotas) {
                        System.out.println(m);
                    }
                    break;
                case 2:
                    System.out.println("\n DÍAS PARA VACUNA");
                    for (PacienteMascota m : mascotas) {
                        m.DiasParaVacuna();
                    }
                    break;
                case 3:
                    PacienteMascota.ActualizarNombreRed("Letirinaria");
                    System.out.println("Nombre de la red actualizado a Letirinaria.");
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcionMenu != 4);
    }
}