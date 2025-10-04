package com.vsm_project.vms.controller;

import com.vsm_project.vms.model.Participation;
import com.vsm_project.vms.service.ParticipationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/participations")
@CrossOrigin(origins = "http://localhost:3000")
public class ParticipationController {

    private final ParticipationService service;

    public ParticipationController(ParticipationService service) {
        this.service = service;
    }

    @GetMapping
    public List<Participation> getAllParticipation() {
        return service.getAllParticipation();
    }

    @GetMapping("/{id}")
    public Participation getParticipationById(@PathVariable Long id) {
        return service.getParticipationById(id)
                .orElseThrow(() -> new RuntimeException("Participation not found with id " + id));
    }

    @PostMapping
    public Participation addParticipation(@RequestBody Participation participation) {
        return service.saveParticipation(participation);
    }

    @PutMapping("/{id}")
    public Participation updateParticipation(@PathVariable Long id, @RequestBody Participation participation) {
        return service.updateParticipation(id, participation);
    }

    @DeleteMapping("/{id}")
    public void deleteParticipation(@PathVariable Long id) {
        service.deleteParticipation(id);
    }
}
