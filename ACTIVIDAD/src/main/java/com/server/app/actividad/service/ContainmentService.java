package com.server.app.actividad.service;

import com.server.app.actividad.model.Specimen;
import com.server.app.actividad.repository.UmbrellaArchive;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContainmentService {

    private final UmbrellaArchive archive;

    public ContainmentService(UmbrellaArchive archive) {
        this.archive = archive;
    }

    public List<Specimen> filterByVirus(String virus) {
        return archive.findAll().stream()
                .filter(s -> s.getVirusBase().equalsIgnoreCase(virus))
                .toList();
    }

    public List<Specimen> filterByStatus(String status) {
        return archive.findAll().stream()
                .filter(s -> s.getEstado().equalsIgnoreCase(status))
                .toList();
    }

    public List<String> activeViruses() {
        return archive.findAll().stream()
                .filter(s -> s.getEstado().equalsIgnoreCase("En libertad"))
                .map(Specimen::getVirusBase)
                .distinct()
                .collect(Collectors.toList());
    }
}