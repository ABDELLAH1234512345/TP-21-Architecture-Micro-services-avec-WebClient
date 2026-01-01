package com.example.client.entities;

import jakarta.persistence.*;

/**
 * Entité Client.
 * 
 * @author Halmaoui Abdellah
 */
@Entity
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private Float age;

    /**
     * Constructeur par défaut.
     */
    public Client() {
    }

    /**
     * Constructeur avec paramètres.
     * 
     * @param id  identifiant
     * @param nom nom du client
     * @param age age du client
     */
    public Client(Long id, String nom, Float age) {
        this.id = id;
        this.nom = nom;
        this.age = age;
    }

    /**
     * Récupère l'identifiant.
     * 
     * @return id
     */
    public Long getId() {
        return id;
    }

    /**
     * Définit l'identifiant.
     * 
     * @param id id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Récupère le nom.
     * 
     * @return nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Définit le nom.
     * 
     * @param nom nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Récupère l'âge.
     * 
     * @return age
     */
    public Float getAge() {
        return age;
    }

    /**
     * Définit l'âge.
     * 
     * @param age age
     */
    public void setAge(Float age) {
        this.age = age;
    }
}
