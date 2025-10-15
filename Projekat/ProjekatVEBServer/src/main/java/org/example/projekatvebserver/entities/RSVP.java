package org.example.projekatvebserver.entities;

import java.time.LocalDateTime;

public class RSVP {
    private int id;
    private Integer idAutora;
    private int idEventa;
    private LocalDateTime datumPrijave;

    public RSVP() {

    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Integer getIdAutora() {
        return idAutora;
    }
    public void setIdAutora(Integer idAutora) {
        this.idAutora = idAutora;
    }
    public int getIdEventa() {
        return idEventa;
    }
    public void setIdEventa(int idEventa) {
        this.idEventa = idEventa;
    }
    public LocalDateTime getDatumPrijave() {
        return datumPrijave;
    }
    public void setDatumPrijave(LocalDateTime datumPrijave) {
        this.datumPrijave = datumPrijave;
    }

}
