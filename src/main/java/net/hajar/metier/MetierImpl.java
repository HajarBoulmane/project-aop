package net.hajar.metier;


import java.util.HashMap;
import java.util.Map;

public class MetierImpl implements IMetierBanque {
    private Map<Long, Compte> comptes = new HashMap<>();

    public void addCompte(Compte c) {
        comptes.put(c.getCode(), c);
    }
    public void verser(Long code, double montant) {
        Compte c = comptes.get(code);
        c.setSolde(c.getSolde() + montant);
    }
    public void retirer(Long code, double montant) {
        Compte c = comptes.get(code);
        c.setSolde(c.getSolde() - montant); // pas de test : l'aspect patch le fait
    }
    public Compte consulter(Long code) {
        return comptes.get(code);
    }
}