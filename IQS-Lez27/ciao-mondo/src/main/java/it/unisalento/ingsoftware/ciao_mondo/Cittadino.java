package it.unisalento.ingsoftware.ciao_mondo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Cittadino {
    private String nome;
    private String cognome;
    private Citta citta; //Dipendenza

    @Autowired
    public Cittadino(Citta citta) {
        System.out.println("Iniezione della dipendenza");
        this.citta = citta;
    }

    //@Autowired Inserito solo come esempio
    public Cittadino(Citta citta, String nome, String cognome) {
        System.out.println("Iniezione della dipendenza");
        this.citta = citta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void ciaoCittadino() {
        System.out.println("Ciao " + getNome() + " " + getCognome());
        System.out.println("Che vivi a " + citta.getNome() + "!");
    }
}
