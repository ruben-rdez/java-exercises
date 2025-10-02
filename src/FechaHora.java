import java.time.*;

public class FechaHora {
    public static void main(String[] args) {
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        System.out.println("Fecha y hora actual: " + fechaHoraActual);

        LocalDate nacimiento = LocalDate.of(1990, 5, 15);
        System.out.println("Fecha de nacimiento: " + nacimiento);

        LocalTime horaActual = LocalTime.now();
        System.out.println("Hora actual: " + horaActual);

        LocalTime horaNacimiento = LocalTime.of(10, 30);
        System.out.println("Hora de nacimiento: " + horaNacimiento);

        LocalDateTime fechaHoraNacimiento = LocalDateTime.of(nacimiento, horaNacimiento);
        System.out.println("Fecha y hora de nacimiento: " + fechaHoraNacimiento);

        LocalDateTime fechaHoraFutura = LocalDateTime.of(2025, 12, 25, 15, 0);
        System.out.println("Fecha y hora futura: " + fechaHoraFutura);

        ZonedDateTime zonaHoraria = ZonedDateTime.now(ZoneId.of("America/New_York"));
        System.out.println("Zona horaria actual: " + zonaHoraria);

        Instant instante = Instant.now();
        System.out.println("Instante actual: " + instante);

        Period periodo = Period.between(nacimiento, LocalDate.now());
        System.out.println("Edad: " + periodo.getYears() + " años, " +
                periodo.getMonths() + " meses, " +
                periodo.getDays() + " días");

        Duration duracion = Duration.between(horaNacimiento, horaActual);
        System.out.println("Duración desde la hora de nacimiento: " +
                duracion.toHours() + " horas, " +
                duracion.toMinutes() % 60 + " minutos, " +
                duracion.getSeconds() % 60 + " segundos");
    }
}
