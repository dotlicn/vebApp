package org.example.projekatvebserver.entities;


public class User {
    private Long id;
    private String email;
    private String ime;
    private String prezime;
    private Tip tip;
    private int status;
    private String lozinkaHash;

    public boolean isActive() {
        return this.status == 1;
    }

    public enum Tip {
        ADMIN,
        EVENT_CREATOR
    }

    public User() {}
    public User(Long id, String email, String ime, String prezime, Tip tip,int status, String lozinkaHash) {
        this.id = id;
        this.email = email;
        this.ime = ime;
        this.prezime = prezime;
        this.tip = tip;
        this.status = status;
        this.lozinkaHash = lozinkaHash;
    }

    public Long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public Tip getTip() {
        return tip;
    }

    public void setTip(Tip tip) {
        this.tip = tip;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getLozinkaHash() {
        return lozinkaHash;
    }

    public void setLozinkaHash(String lozinkaHash) {
        this.lozinkaHash = lozinkaHash;
    }
}
