package ma.formations.msa.tpjms.controller;
import ma.formations.msa.tpjms.model.Commande;
import ma.formations.msa.tpjms.validation.Validation;
import ma.formations.msa.tpjms.producer.CommandeProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CommandeController {

    private final CommandeProducer producer;

    public CommandeController(CommandeProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/commandes")
    public ResponseEntity<String> creerCommande(
            @RequestBody Commande commande) {

        String erreur = Validation.erreurCommande(commande);
        if (erreur != null) return ResponseEntity.badRequest().body(erreur);

        producer.envoyerCommande(commande);

        return ResponseEntity.accepted()
                .body("Commande envoyée : " + commande.getId());
    }

    @PostMapping("/notifications")
    public ResponseEntity<String> notifier(
            @RequestParam String message) {

        if (Validation.vide(message)) {
            return ResponseEntity.badRequest().body("Message obligatoire");
        }

        producer.envoyerNotification(message);

        return ResponseEntity.accepted()
                .body("Notification publiée");
    }
}