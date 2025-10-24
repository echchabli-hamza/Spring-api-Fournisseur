package org.example.services.impl;


import org.example.entities.Fournisseur;
import org.example.repositories.FournisseurRepository;
import org.example.services.FournisseurService;

import java.util.List;
import java.util.Optional;

public class FournisseurServiceImpl implements FournisseurService {


    private  FournisseurRepository fr ;

    public  FournisseurServiceImpl(FournisseurRepository fro){

        this.fr = fro;

    }


    @Override
    public Fournisseur add(Fournisseur f){

      return   fr.save(f);

    }
    @Override
    public Fournisseur modifier(Fournisseur f){

        return fr.save(f);

    }

    @Override
    public void supprimer(Long id){

        fr.deleteById(id);

    }
    @Override
    public List<Fournisseur> getAllF()
    {
        return fr.findAll();

    }
    @Override
    public Optional<Fournisseur> getById(Long id)
    {

        return fr.findById(id);


    }

    public List<Fournisseur> getByNom(String nom) {
        return fr.findByContact(nom);
    }

    public List<Fournisseur> getByEmailDomain(String domain) {
        return fr.findByEmailEndingWith(domain);
    }









}
