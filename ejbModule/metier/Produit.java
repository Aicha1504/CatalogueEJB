package metier;
import java.io.Serializable;
import jakarta.persistence.*;
@Entity
@Table(name="PRODUITS")
public class Produit implements Serializable {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProduit;
    
    private String nomProduit;
    private double prix;
    
    public Produit() {
        super();
    }
    
    public Produit(String nomProduit, double prix) {
        super();
        this.nomProduit = nomProduit;
        this.prix = prix;
    }
    
    // Getters et Setters
    public Long getIdProduit() {
        return idProduit;
    }
    
    public void setIdProduit(Long idProduit) {
        this.idProduit = idProduit;
    }
    
    public String getNomProduit() {
        return nomProduit;
    }
    
    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }
    
    public double getPrix() {
        return prix;
    }
    
    public void setPrix(double prix) {
        this.prix = prix;
    }
}