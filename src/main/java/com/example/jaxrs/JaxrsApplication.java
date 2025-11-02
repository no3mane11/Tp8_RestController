package com.example.jaxrs;

import com.example.jaxrs.entities.Compte;
import com.example.jaxrs.entities.TypeCompte;
import com.example.jaxrs.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.Date;

@SpringBootApplication
public class JaxrsApplication {

    public static void main(String[] args) {
        SpringApplication.run(JaxrsApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            compteRepository.save(new Compte(Math.random() * 9000, new Date(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(Math.random() * 9000, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(Math.random() * 9000, new Date(), TypeCompte.EPARGNE));

            System.out.println("=== COMPTES CRÉÉS AVEC SUCCÈS ===");
            compteRepository.findAll().forEach(System.out::println);

            System.out.println("\n=== ACCÈS H2 CONSOLE ===");
            System.out.println("URL : http://localhost:8080/h2-console");
            System.out.println("JDBC URL : jdbc:h2:mem:testdb");
            System.out.println("Username : sa");
            System.out.println("Password : (vide)");
        };
    }
}
