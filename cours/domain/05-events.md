# Module 05 : Domain Events

## 💡 Concept
Un **Domain Event** est quelque chose qui s'est passé dans le domaine et dont les autres parties du système doivent être informées. 
Il permet de **découpler** les fonctionnalités.

### ✅ Pourquoi les utiliser ?
1. **Notifications** : Envoyer un SMS quand un transfert est réussi sans que le `Wallet` sache comment envoyer un SMS.
2. **Effets de bord** : Mettre à jour des statistiques, générer une facture.
3. **Event Sourcing** : Reconstruire l'état d'un objet à partir de ses événements (concept avancé).

---

## 🛠️ Exemple : MoneySentEvent
```java
public record MoneySentEvent(
    UUID transferId,
    UUID senderId,
    Money amount,
    LocalDateTime occurredAt
) {}
```

---

## 📝 Exercices

### Exercice 1 (Simple) : Event Definition
- **Objectif** : Créer l'événement `AccountBlockedEvent` déclenché après 3 tentatives de code PIN erroné.

### Exercice 2 (Avancé) : Event Publisher Port
- **Objectif** : Créer une interface `DomainEventPublisher` dans le domaine.