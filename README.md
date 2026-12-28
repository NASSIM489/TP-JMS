# TP JMS · Commandes et notifications

Adaptation du [projet de saraberrad](https://github.com/saraberrad/tpjms/tree/d642290b41732d5cc38798dac05f4fe02c4aba50).
Cette version ajoute des contrôles avant publication, une configuration du broker par variables d’environnement, des tests et cinq requêtes de démonstration.

## Démarrage sous Windows

Utiliser un JDK 17 et un broker ActiveMQ Classic démarré avec OpenWire sur le port 61616.
Par défaut, le TP se connecte à `tcp://localhost:61616` avec les identifiants locaux `admin` / `admin`.
Si nécessaire, définir `BROKER_URL`, `BROKER_USER` et `BROKER_PASSWORD` dans la session PowerShell. Garder les mots de passe personnels hors du dépôt.

Dans le dossier qui contient pom.xml, lancer les tests puis démarrer le serveur si le build réussit.

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

Avec Maven déjà installé, utiliser `mvn test` puis `mvn spring-boot:run`.
Le premier démarrage nécessite un accès à Maven Central.

## Démonstration

Dans VS Code, ouvrir requests.http avec REST Client. Exécuter chaque requête séparément et observer la console de Spring Boot.

| Requête | HTTP attendu | Effet attendu |
| --- | --- | --- |
| Commande C-01 | 202 | Un consommateur de la file jms.command traite la commande. |
| Notification C-01 | 202 | Les abonnés Email et SMS de notifications.topic écrivent chacun une ligne dans les logs. |
| Commande sans montant | 400 | Le contrôleur refuse la commande avant l’envoi. |
| Notification vide | 400 | Le producteur reste inactif. |
| Montant négatif | 202 | Le consommateur lève une exception. Une relivraison dépend de la configuration JMS. |

Le code 202 confirme que la publication a été acceptée. Le traitement se poursuit de façon asynchrone. Les abonnés simulent l’envoi par des logs.

## Portée des tests

ValidationTest vérifie les champs. CommandeControllerTest utilise un producteur simulé pour vérifier les réponses et les appels. TpjmsApplicationTests charge le contexte Spring. Le workflow GitHub Actions lance ces tests à chaque push ou pull request. Vérifier la livraison réelle avec les requêtes ci-dessus et un broker actif.
