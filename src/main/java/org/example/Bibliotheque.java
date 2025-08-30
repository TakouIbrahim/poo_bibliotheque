package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Bibliotheque {

    private List<Livre> livres= new ArrayList<>();

    public List<Livre> getLivres() {
        return livres;
    }

    public void addLivres(Livre livres) {
        this.livres.add(livres);
    }

    public List<Livre> findByAuteur(String auteur){
        List<Livre> response = new ArrayList<>();
        response = this.livres.stream().filter(l -> l.getAuteur().equals(auteur)).toList();
        return response;
    }
}
