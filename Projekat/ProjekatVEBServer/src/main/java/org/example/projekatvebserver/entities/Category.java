package org.example.projekatvebserver.entities;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class Category {
    private Integer id;

    @NotNull(message = "Naziv polje je obavezno")
    @NotEmpty(message = "Naziv polje je obavezno")
    private String naziv;

    @NotNull(message = "Opis polje je obavezno")
    @NotEmpty(message = "Opis polje je obavezno")
    private String opis;
    public Category() {}
    public Category(Integer id,String naziv, String opis) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
}
