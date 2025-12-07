package metier;

import java.util.List;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Stateless(name = "CATAL")
public class CatalogueEJBImpl implements ICatalogueRemote, ICatalogueLocal {

    @PersistenceContext(unitName = "CatalogueEJB")
    private EntityManager em;

    // 1. AJOUTER UN PRODUIT
    @Override
    public void addProduit(Produit p) {
        em.persist(p);
    }

    // 2. LISTER TOUS LES PRODUITS
    @Override
    public List<Produit> getAllProduits() {
        // CORRECTION: Utiliser 'Produit' (le nom de la classe/entité) au lieu de 'Product'
        Query req = em.createQuery("select p from Produit p");
        return req.getResultList();
    }

    // 3. RECHERCHER PAR MOT-CLÉ
    @Override
    public List<Produit> getProduitsParMotCle(String mc) {
        // CORRECTION: Utiliser 'Produit' (le nom de la classe/entité) au lieu de 'Product'
        Query req = em.createQuery("select p from Produit p where p.nomProduit like :mc");
        req.setParameter("mc", "%" + mc + "%");
        return req.getResultList();
    }

    // 4. TROUVER UN PRODUIT PAR ID
    @Override
    public Produit getProduit(Long idP) {
        return em.find(Produit.class, idP);
    }

    // 5. SUPPRIMER UN PRODUIT
    @Override
    public void removeProduit(Long idP) {
        Produit p = em.find(Produit.class, idP);
        if (p != null) {
            // Il faut faire un merge pour que l'objet soit dans le contexte de persistence avant de le supprimer
            em.remove(em.merge(p));
        }
    }

    // 6. MODIFIER UN PRODUIT
    @Override
    public void updateProduit(Produit p) {
        em.merge(p);
    }
}