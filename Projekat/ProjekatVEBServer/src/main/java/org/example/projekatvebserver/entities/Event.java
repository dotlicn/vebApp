package org.example.projekatvebserver.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class Event {
    int id;
    String naslov;
    String opis;
    LocalDateTime vreme_Kreiranja;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    LocalDateTime datum_Odrzavanja;
    @JsonProperty("datumString")
    private String datumString;
    String lokacija;
    int broj_Poseta;
    int autor;
    int kategorija_id;
    int max_kapacitet;
    String autorIme;
    String kategorijaIme;

    public Event() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNaslov() {
        return naslov;
    }

    public void setNaslov(String naslov) {
        this.naslov = naslov;
    }

    public String getOpis() {
        return opis;
    }

    public String getDatumString() {
        return datumString;
    }

    public void setDatumString(String datumString) {
        this.datumString = datumString;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public LocalDateTime getVreme_Kreiranja() {
        return vreme_Kreiranja;
    }

    public void setVreme_Kreiranja(LocalDateTime vreme_Kreiranja) {
        this.vreme_Kreiranja = vreme_Kreiranja;
    }

    public LocalDateTime getDatum_Odrzavanja() {
        return datum_Odrzavanja;
    }

    public void setDatum_Odrzavanja(LocalDateTime datum_Odrzavanja) {
        this.datum_Odrzavanja = datum_Odrzavanja;
    }

    public String getLokacija() {
        return lokacija;
    }

    public void setLokacija(String lokacija) {
        this.lokacija = lokacija;
    }

    public int getBroj_Poseta() {
        return broj_Poseta;
    }

    public void setBroj_Poseta(int broj_Poseta) {
        this.broj_Poseta = broj_Poseta;
    }

    public int getAutor() {
        return autor;
    }

    public void setAutor(int autor) {
        this.autor = autor;
    }

    public int getKategorija_id() {
        return kategorija_id;
    }

    public void setKategorija_id(int kategorija_id) {
        this.kategorija_id = kategorija_id;
    }

    public int getMax_kapacitet() {
        return max_kapacitet;
    }

    public void setMax_kapacitet(int max_kapacitet) {
        this.max_kapacitet = max_kapacitet;
    }
    public String getAutorIme() {
        return autorIme;
    }
    public void setAutorIme(String autorIme) {
        this.autorIme = autorIme;
    }
    public String getKategorijaIme() {
        return kategorijaIme;
    }
    public void setKategorijaIme(String kategorijaIme) {
        this.kategorijaIme = kategorijaIme;
    }
}
