package org.example.controllers;

import org.example.entities.Fournisseur;
import org.example.services.FournisseurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/fournisseurs") // base URL for all endpoints
public class FournisseurController {

    private final FournisseurService fs;

    public FournisseurController(FournisseurService fs) {
        this.fs = fs;
    }

    @PostMapping
    public Fournisseur create(@RequestBody Fournisseur f) {
        return fs.add(f);
    }

    @PutMapping("/{id}")
    public Fournisseur update(@PathVariable Long id, @RequestBody Fournisseur f) {
        f.setId(id); // assuming your Fournisseur entity has setId()
        return fs.modifier(f);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        fs.supprimer(id);
    }

    @GetMapping
    public List<Fournisseur> getAllFF() {
        return fs.getAllF();
    }

    @GetMapping("/{id}")
    public Optional<Fournisseur> oneById(@PathVariable Long id) {
        return fs.getById(id);
    }



    @GetMapping("/search/nom")
    public List<Fournisseur> getByNom(@RequestParam("nom") String nom) {
        return fs.getByNom(nom);
    }


    @GetMapping("/search/email")
    public List<Fournisseur> getByEmailDomain(@RequestParam("email") String domain) {
        return fs.getByEmailDomain(domain);
    }



}
