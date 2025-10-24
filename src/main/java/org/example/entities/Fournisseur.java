package org.example.entities;



import jakarta.persistence.*;


@Entity
@Table(name = "Fournisseurs")
public class Fournisseur  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "societe", nullable = false)
    private  String societe ;
    @Column(name = "adresse", nullable = false)
    private  String adresse;
    @Column(name = "Contact", nullable = false)
    private String Contact;

    @Column(name = "email", nullable = false)
    private String email ;

    @Column(name = "telephone", nullable = false)
    private String telephone ;

    @Column(name = "ville", nullable = false)
    private String ville ;

    @Column(name = "ICE", nullable = false)
    private String ICE ;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSociete() {
        return societe;
    }

    public void setSociete(String societe) {
        this.societe = societe;
    }

    public String getICE() {
        return ICE;
    }

    public void setICE(String ICE) {
        this.ICE = ICE;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return Contact;
    }

    public void setContact(String contact) {
        Contact = contact;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }


}
