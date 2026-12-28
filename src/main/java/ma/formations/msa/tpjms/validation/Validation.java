package ma.formations.msa.tpjms.validation;

import ma.formations.msa.tpjms.model.Commande;

public final class Validation {
    private Validation() {}

    public static String erreurCommande(Commande commande) {
        if (commande == null || vide(commande.getId())) return "Identifiant obligatoire";
        if (vide(commande.getClient())) return "Client obligatoire";
        if (commande.getMontant() == null) return "Montant obligatoire";
        // Le consommateur gère les montants négatifs pour illustrer la relivraison JMS.
        return null;
    }

    public static boolean vide(String texte) {
        return texte == null || texte.isBlank();
    }
}
