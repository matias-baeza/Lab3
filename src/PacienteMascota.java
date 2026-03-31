import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {
    private String nombreMascota;
    private Especie especie;
    private int pesoIdeal;
    private String nombreDueño;
    private LocalDate fechaProximaVacuna;
    private static String nombreRedVeterinaria = "VetPlus";

    public PacienteMascota(String nombreMascota, Especie especie, int pesoIdeal, String nombreDueño, LocalDate fechaProximaVacuna) {
        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.pesoIdeal = pesoIdeal;
        this.nombreDueño = nombreDueño;
        this.fechaProximaVacuna = fechaProximaVacuna;
    }
    public void DiasParaVacuna(){
        LocalDate hoy = LocalDate.now();
        LocalDate Caninos = LocalDate.of(2026, 04, 15);
        LocalDate Felinos = LocalDate.of(2026, 05, 10);
        LocalDate Exoticos = LocalDate.of(2026, 06, 05);
        if (this.especie.equals(Especie.CANINO)){
            long dias = ChronoUnit.DAYS.between(hoy, Caninos);
            System.out.println("Dias para la vacunacion de la mascota: " + dias);
        }
        if (this.especie.equals(Especie.FELINO)){
            long dias = ChronoUnit.DAYS.between(hoy, Felinos);
            System.out.println("Dias para la vacunacion de la mascota: " + dias);
        }
        if (this.especie.equals(Especie.EXOTICO)){
            long dias = ChronoUnit.DAYS.between(hoy, Exoticos);
            System.out.println("Dias para la vacunacion de la mascota: " + dias);
        }
    }
    public static void ActualizarNombreRed(String nuevoNombre){
        nombreRedVeterinaria = nuevoNombre;
    }
}
