package ma.formations.msa.tpjms;

import java.math.BigDecimal;
import ma.formations.msa.tpjms.controller.CommandeController;
import ma.formations.msa.tpjms.model.Commande;
import ma.formations.msa.tpjms.producer.CommandeProducer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CommandeControllerTest {
    private final CommandeProducer producer = mock(CommandeProducer.class);
    private final CommandeController api = new CommandeController(producer);

    @Test
    void rejeterSansPublier() {
        assertEquals(400, api.creerCommande(new Commande()).getStatusCode().value());
        assertEquals(400, api.notifier(" ").getStatusCode().value());
        verifyNoInteractions(producer);
    }

    @Test
    void envoyerSurLesDeuxDestinations() {
        Commande commande = new Commande("C-01", "Rania", BigDecimal.TEN);
        assertEquals(202, api.creerCommande(commande).getStatusCode().value());
        assertEquals(202, api.notifier("Envoi").getStatusCode().value());
        verify(producer).envoyerCommande(commande);
        verify(producer).envoyerNotification("Envoi");
    }
}
