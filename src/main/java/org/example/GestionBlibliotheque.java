package org.example;

import java.time.Instant;
import java.util.Date;

/**
 * Hello world!
 *
 */
public class GestionBlibliotheque
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        Bibliotheque biblio = new Bibliotheque();

        biblio.addLivres(new Livre("Le Petit Prince", "Saint-Exupéry", "agent livre", 20, Date.from(Instant.now())));
        biblio.addLivres(new Livre("1984", "George Orwell", "agent livre", 20, Date.from(Instant.now())));
        biblio.addLivres(new Livre("Animal Farm", "George Orwell", "agent livre", 20, Date.from(Instant.now())));

        System.out.println("Livres de George Orwell :");
        biblio.findByAuteur("George Orwell").forEach(System.out::println);

        System.out.println("\nLivres disponibles :");
        biblio.getLivres().forEach(System.out::println);
    }
}
