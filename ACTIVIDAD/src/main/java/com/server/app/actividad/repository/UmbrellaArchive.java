package com.server.app.actividad.repository;

import com.server.app.actividad.model.Specimen;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UmbrellaArchive {

    public List<Specimen> findAll() {
        return List.of(
                new Specimen("Licker", "T-Virus", 4, "Cabeza", "En libertad"),
                new Specimen("Hunter", "T-Virus", 3, "Cuello", "Contenido"),
                new Specimen("Tyrant", "G-Virus", 5, "Corazón expuesto", "En libertad"),
                new Specimen("Ganado", "Las Plagas", 2, "Cabeza", "Eliminado"),
                new Specimen("Dimitrescu", "Cadou", 5, "Torso", "En libertad")
        );
    }
}