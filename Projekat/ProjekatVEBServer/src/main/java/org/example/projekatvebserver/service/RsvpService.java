package org.example.projekatvebserver.service;

import org.example.projekatvebserver.entities.Event;
import org.example.projekatvebserver.entities.RSVP;
import org.example.projekatvebserver.repository.event.EventRepository;
import org.example.projekatvebserver.repository.rsvp.RsvpRepository;

import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.List;

public class RsvpService {

    @Inject
    RsvpRepository rsvpRepository;
    @Inject
    EventService eventService;

    public List<RSVP> findAllRsvp() {
        return this.rsvpRepository.findAllRsvp();
    }
    public List<RSVP> findByIdEventa(int idEventa) {
        return this.rsvpRepository.findByIdEventa(idEventa);
    }
    public List<RSVP> findByIdAutora(int idAutora) {
        return this.rsvpRepository.findRsvpByUserId(idAutora);
    }
    public void delete(int id) {
        this.rsvpRepository.deleteRSVP(id);
    }
    public RSVP createRSVP(Integer eventId, RSVP rsvp) {
        Event event = eventService.findEventById(eventId);
        if(event != null && event.getMax_kapacitet()<= 0) {
            throw new IllegalArgumentException("Max kapacitet should be greater than 0");
        }
        rsvp.setIdEventa(eventId);
        rsvp.setDatumPrijave(LocalDateTime.now());
        RSVP sacuvan = rsvpRepository.createRSVP(rsvp);
        if(event.getMax_kapacitet()>0){
            event.setMax_kapacitet(event.getMax_kapacitet()-1);
            eventService.updateEvent(event);
        }
        return sacuvan;

    }

}
