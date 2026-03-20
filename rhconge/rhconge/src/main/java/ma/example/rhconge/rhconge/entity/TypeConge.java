package ma.example.rhconge.rhconge.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TypeConge {
    public TypeConge() {}
    public TypeConge(Long id, String libelle, int quotaAnnuel) {
        this.id = id;
        this.libelle = libelle;
        this.quotaAnnuel = quotaAnnuel;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String libelle;
    private int quotaAnnuel;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public int getQuotaAnnuel() { return quotaAnnuel; }
    public void setQuotaAnnuel(int quotaAnnuel) { this.quotaAnnuel = quotaAnnuel; }
}
