package com.vsm_project.vms.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
public class Participation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // avoid jackson/hql lazy init problems
    @ManyToOne
    @JoinColumn(name = "volunteer_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Volunteer volunteer;

    @ManyToOne
    @JoinColumn(name = "event_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Event event;

    private String status;

    public Participation() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Volunteer getVolunteer() { return volunteer; }
    public void setVolunteer(Volunteer volunteer) { this.volunteer = volunteer; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
