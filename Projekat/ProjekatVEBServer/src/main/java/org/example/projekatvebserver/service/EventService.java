package org.example.projekatvebserver.service;

import org.example.projekatvebserver.entities.Event;
import org.example.projekatvebserver.repository.event.EventRepository;

import javax.inject.Inject;
import java.util.List;

public class EventService {
    @Inject
    private EventRepository eventRepository;
    @Inject
    private UserService userService;
    @Inject
    private CategoryService categoryService;

    public Event findEventById(Integer id) {
        Event event = eventRepository.findEventById(id);
        event.setAutorIme(userService.findUserById(event.getAutor()).getIme());
        event.setKategorijaIme(categoryService.findCategoryById(event.getKategorija_id()).getNaziv());
        return event;
    }
    public List<Event> findAllEvents() {
        return eventRepository.findAllEvents();
    }
    public Event createEvent(Event event) {
        return this.eventRepository.createEvent(event);
    }
    public Event updateEvent(Event event) {
        return this.eventRepository.updateEvent(event);

    }
    public void deleteEvent(Integer id) {
        eventRepository.deleteEvent(id);
    }
    public Event clickOnEvent(int id) {
        Event event = eventRepository.findEventById(id);
        if (event != null) {
            event.setBroj_Poseta(event.getBroj_Poseta() + 1);
            return eventRepository.updateEvent(event);
        }
        return null;
    }
    public List<Event> searchEvents(String tekst, int page) {
        return eventRepository.searchEvents(tekst,page);
    }
    public List<Event> pronadjiPoIdKategorija(Integer kategorija_id, int page) {
        return eventRepository.pronadjiPoIdKategorija(kategorija_id, page);
    }
    public List<Event> find10Events(int page) {
        return eventRepository.find10Events(page);

    }

}
