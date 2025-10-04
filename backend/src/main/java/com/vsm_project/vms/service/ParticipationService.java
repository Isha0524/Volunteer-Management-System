package com.vsm_project.vms.service;

import com.vsm_project.vms.model.Event;
import com.vsm_project.vms.model.Participation;
import com.vsm_project.vms.model.Volunteer;
import com.vsm_project.vms.repository.EventRepository;
import com.vsm_project.vms.repository.ParticipationRepository;
import com.vsm_project.vms.repository.VolunteerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipationService {

    private final ParticipationRepository participationRepository;
    private final VolunteerRepository volunteerRepository;
    private final EventRepository eventRepository;

    public ParticipationService(ParticipationRepository participationRepository,
                                VolunteerRepository volunteerRepository,
                                EventRepository eventRepository) {
        this.participationRepository = participationRepository;
        this.volunteerRepository = volunteerRepository;
        this.eventRepository = eventRepository;
    }

    public List<Participation> getAllParticipation() {
        return participationRepository.findAll();
    }

    public Optional<Participation> getParticipationById(Long id) {
        return participationRepository.findById(id);
    }

    // Save - resolve volunteer & event to managed entities
    public Participation saveParticipation(Participation participation) {
        // Resolve volunteer
        if (participation.getVolunteer() != null && participation.getVolunteer().getId() != null) {
            Volunteer v = volunteerRepository.findById(participation.getVolunteer().getId())
                    .orElseThrow(() -> new RuntimeException("Volunteer not found with id " + participation.getVolunteer().getId()));
            participation.setVolunteer(v);
        } else {
            throw new RuntimeException("Volunteer id is required");
        }

        // Resolve event
        if (participation.getEvent() != null && participation.getEvent().getId() != null) {
            Event ev = eventRepository.findById(participation.getEvent().getId())
                    .orElseThrow(() -> new RuntimeException("Event not found with id " + participation.getEvent().getId()));
            participation.setEvent(ev);
        } else {
            throw new RuntimeException("Event id is required");
        }

        if (participation.getStatus() == null) {
            participation.setStatus("Registered");
        }

        return participationRepository.save(participation);
    }

    public Participation updateParticipation(Long id, Participation participation) {
        return participationRepository.findById(id).map(existing -> {
            // update volunteer/event/status if provided (resolve to managed)
            if (participation.getVolunteer() != null && participation.getVolunteer().getId() != null) {
                Volunteer v = volunteerRepository.findById(participation.getVolunteer().getId())
                        .orElseThrow(() -> new RuntimeException("Volunteer not found with id " + participation.getVolunteer().getId()));
                existing.setVolunteer(v);
            }
            if (participation.getEvent() != null && participation.getEvent().getId() != null) {
                Event ev = eventRepository.findById(participation.getEvent().getId())
                        .orElseThrow(() -> new RuntimeException("Event not found with id " + participation.getEvent().getId()));
                existing.setEvent(ev);
            }
            if (participation.getStatus() != null) existing.setStatus(participation.getStatus());
            return participationRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Participation not found with id " + id));
    }

    public void deleteParticipation(Long id) {
        if (!participationRepository.existsById(id)) {
            throw new RuntimeException("Participation not found with id " + id);
        }
        participationRepository.deleteById(id);
    }
}
