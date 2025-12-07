package metier;

import java.util.List;
import jakarta.ejb.Remote;

@Remote
public interface ICatalogueRemote {
    public void addProduit(Produit p);
    public List<Produit> getAllProduits();
    public List<Produit> getProduitsParMotCle(String mc);
    public Produit getProduit(Long idP);
    public void removeProduit(Long idP);
    public void updateProduit(Produit p);
}