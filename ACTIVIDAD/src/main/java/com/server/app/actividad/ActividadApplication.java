package com.server.app.actividad;

import com.server.app.actividad.model.Specimen;
import com.server.app.actividad.service.ContainmentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ActividadApplication {

    public static void main(String[] args) {
        SpringApplication.run(ActividadApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(ContainmentService service) {
        return args -> {

            System.out.println("=== UMBRELLA REPORT ===");

            service.filterByVirus("T-Virus").forEach(this::print);
            service.filterByStatus("En libertad").forEach(this::print);

            System.out.println("\n=== VIRUS ACTIVOS ===");

            service.activeViruses().forEach(v ->
                    System.out.println("[S.T.A.R.S-REPORT] Virus: " + v)
            );
        };
    }

    private void print(Specimen s) {
        System.out.println(
                "[S.T.A.R.S-REPORT] Nombre: " + s.getNombre() +
                        " | Nivel de Peligro: " + s.getNivelPeligro() +
                        " | Punto Débil: " + s.getPuntoDebil()
        );
    }
}