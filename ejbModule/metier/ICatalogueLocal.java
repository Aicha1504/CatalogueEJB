package metier;

import java.util.List;
import jakarta.ejb.Local;

@Local
public interface ICatalogueLocal {
    public void addProduit(Produit p);
    public List<Produit> getAllProduits();
    public List<Produit> getProduitsParMotCle(String mc);
    public Produit getProduit(Long idP);
    public void removeProduit(Long idP);
    public void updateProduit(Produit p);
}