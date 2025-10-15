package org.example.projekatvebserver.resources;

import org.example.projekatvebserver.entities.RSVP;
import org.example.projekatvebserver.service.RsvpService;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/rsvp")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RsvpResource {
    @Inject
    private RsvpService rsvpService;

    @GET
    public List<RSVP> findAllRsvp(){
        return this.rsvpService.findAllRsvp();
    }
    @Path("/events/{eventId}")
    @POST
    public RSVP createRsvp(@PathParam("eventId") Integer eventId, RSVP rsvp) {
        return this.rsvpService.createRSVP(eventId,rsvp);
    }
    @Path("/{id}")
    @DELETE
    public void deleteRsvp(@PathParam("id") Integer id) {
     this.rsvpService.delete(id);
    }

}
