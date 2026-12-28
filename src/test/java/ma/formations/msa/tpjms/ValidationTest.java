package ma.formations.msa.tpjms;

import java.math.BigDecimal;
import ma.formations.msa.tpjms.model.Commande;
import ma.formations.msa.tpjms.validation.Validation;
import org.junit.jupiter.api.Test;

class ValidationTest {
    @Test
    void verifierLesEntrees() {
        verifier(Validation.erreurCommande(null) != null);
        verifier(Validation.erreurCommande(new Commande(" ", "Ali", BigDecimal.ONE)) != null);
        verifier(Validation.erreurCommande(new Commande("A", null, BigDecimal.ONE)) != null);
        verifier(Validation.erreurCommande(new Commande("A", "Ali", null)) != null);
        verifier(Validation.erreurCommande(new Commande("A", "Ali", BigDecimal.ZERO)) == null);
        verifier(Validation.erreurCommande(new Commande("B", "Ali", BigDecimal.TEN)) == null);
        verifier(Validation.erreurCommande(new Commande("C", "Ali", BigDecimal.ONE.negate())) == null);
        verifier(Validation.vide("  "));
        verifier(!Validation.vide("Expédiée"));
    }

    private static void verifier(boolean condition) {
        if (!condition) throw new AssertionError();
    }
}
