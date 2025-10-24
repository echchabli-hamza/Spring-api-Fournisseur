package org.example.services;


import org.example.entities.Fournisseur;

import java.util.List;
import java.util.Optional;

public interface FournisseurService {


     Fournisseur add(Fournisseur f);

     Fournisseur modifier(Fournisseur f);


     void supprimer(Long id);

     List<Fournisseur> getAllF();

    Optional<Fournisseur> getById(Long id);

    List<Fournisseur> getByNom(String nom);

    List<Fournisseur> getByEmailDomain(String domain);



}
