package org.example.projekatvebserver.repository.rsvp;

import org.example.projekatvebserver.entities.RSVP;

import java.util.List;

public interface RsvpRepository {

    List<RSVP> findByIdEventa(int idEventa);
    List<RSVP> findAllRsvp();
    void deleteRSVP(int id);
    List<RSVP> findRsvpByUserId(int idAutora);
    RSVP createRSVP(RSVP rsvp);
}
