package org.example.repositories;

import org.example.entities.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FournisseurRepository  extends JpaRepository<Fournisseur, Long> {

    List<Fournisseur> findByContact(String nom);

    List<Fournisseur> findByEmailEndingWith(String domain);


}
