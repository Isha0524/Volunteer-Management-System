package com.vsm_project.vms.service;

import com.vsm_project.vms.model.Volunteer;
import com.vsm_project.vms.repository.VolunteerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VolunteerService {

    private final VolunteerRepository volunteerRepository;

    public VolunteerService(VolunteerRepository volunteerRepository) {
        this.volunteerRepository = volunteerRepository;
    }

    // Get all volunteers
    public List<Volunteer> getAllVolunteers() {
        return volunteerRepository.findAll();
    }

    // Get volunteer by ID
    public Optional<Volunteer> getVolunteerById(Long id) {
        return volunteerRepository.findById(id);
    }

    // Save new volunteer
    public Volunteer saveVolunteer(Volunteer volunteer) {
        return volunteerRepository.save(volunteer);
    }

    // Update volunteer
    public Volunteer updateVolunteer(Long id, Volunteer updatedVolunteer) {
        return volunteerRepository.findById(id)
                .map(v -> {
                    v.setName(updatedVolunteer.getName());
                    v.setEmail(updatedVolunteer.getEmail());
                    v.setPhone(updatedVolunteer.getPhone());
                    v.setJoinedDate(updatedVolunteer.getJoinedDate());
                    return volunteerRepository.save(v);
                }).orElseThrow(() -> new RuntimeException("Volunteer not found with id " + id));
    }

    // Delete volunteer
    public void deleteVolunteer(Long id) {
        if (!volunteerRepository.existsById(id)) {
            throw new RuntimeException("Volunteer not found with id " + id);
        }
        volunteerRepository.deleteById(id);
    }
}
