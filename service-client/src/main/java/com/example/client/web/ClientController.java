package com.example.client.web;

import com.example.client.entities.Client;
import com.example.client.repositories.ClientRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour les clients.
 * 
 * @author Halmaoui Abdellah
 */
@RestController
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientRepository repo;

    /**
     * Constructeur avec injection de dépendances.
     * 
     * @param repo repository des clients
     */
    public ClientController(ClientRepository repo) {
        this.repo = repo;
    }

    /**
     * Récupère la liste de tous les clients.
     * 
     * @return liste des clients
     */
    @GetMapping
    public List<Client> findAll() {
        return repo.findAll();
    }

    /**
     * Récupère un client par son identifiant.
     * 
     * @param id identifiant du client
     * @return le client trouvé ou null
     */
    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    /**
     * Enregistre un nouveau client.
     * 
     * @param c le client à enregistrer
     * @return le client enregistré
     */
    @PostMapping
    public Client save(@RequestBody Client c) {
        return repo.save(c);
    }
}
