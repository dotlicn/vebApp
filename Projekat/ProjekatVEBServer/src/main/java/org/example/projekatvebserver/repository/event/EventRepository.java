package org.example.projekatvebserver.repository.event;

import org.example.projekatvebserver.entities.Event;

import java.util.List;

public interface EventRepository {
     Event createEvent(Event event);
     Event updateEvent(Event event);
     void deleteEvent(Integer id);
     Event findEventById(Integer id);
     List<Event> findAllEvents();
     List<Event> searchEvents(String tekst,int page);
     List<Event> pronadjiPoIdKategorija(Integer kategorija_id,int page);
     List<Event> find10Events(int page);
}
