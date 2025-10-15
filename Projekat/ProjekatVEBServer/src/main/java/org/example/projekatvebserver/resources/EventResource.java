package org.example.projekatvebserver.resources;


import org.example.projekatvebserver.entities.Event;
import org.example.projekatvebserver.service.EventService;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Path("/events")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EventResource {
   @Inject
    private EventService eventService;

   @GET
    public List<Event> getEvents(@QueryParam("page") @DefaultValue("1") int page) {
       return this.eventService.find10Events(page);
   }
   @POST
    public Event createEvent(Event event) {

       if (event.getDatumString() != null) {
           Instant instant = Instant.parse(event.getDatumString());
           LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
           event.setDatum_Odrzavanja(dateTime);
       }
       return this.eventService.createEvent(event);
   }
   @PUT
   @Path("/{id}")
   public Event updateCategory(@PathParam("id") Integer id, Event event) {
       event.setId(id);
       if (event.getDatumString() != null) {
           Instant instant = Instant.parse(event.getDatumString());
           LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
           event.setDatum_Odrzavanja(dateTime);
       }
       return eventService.updateEvent(event);
   }
    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Integer id) {
        this.eventService.deleteEvent(id);
    }
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Event findEventById(@PathParam("id") Integer id) {
       return this.eventService.findEventById(id);
    }
    @GET
    @Path("/{id}/click")
    public Event clickEvent(@PathParam("id") int id) {
        return eventService.clickOnEvent(id);
    }
    @GET
    @Path("/search")
    public List<Event> searchEvents(@QueryParam("tekst") String tekst, @QueryParam("page") @DefaultValue("1") int page ) {
       return this.eventService.searchEvents(tekst,page);
    }
    @GET
    @Path("/category/{categoryId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Event> getEventsByCategory(@PathParam("categoryId") Integer categoryId, @QueryParam("page") @DefaultValue("1") int page ) {
        return eventService.pronadjiPoIdKategorija(categoryId,page);
    }



}
