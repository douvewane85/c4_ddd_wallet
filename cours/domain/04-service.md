# Module 04 : Domain Services

## 💡 Concept
Parfois, une logique métier ne semble appartenir à aucune Entité ou Value Object en particulier, souvent parce qu'elle implique plusieurs agrégats ou des calculs complexes. On utilise alors un **Domain Service**.

### ✅ Quand l'utiliser ?
1. Le calcul implique plusieurs agrégats différents.
2. La logique nécessite un accès à un service externe (ex: taux de change en temps réel).
3. Le concept métier est une "action" plutôt qu'un "objet".

---

## 🛠️ Exemple : TransferService
```java
public class TransferService {
    public void transfer(Wallet sender, Wallet receiver, Money amount) {
        sender.debit(amount);
        receiver.credit(amount);
        // Logique de frais de transfert...
    }
}
```

---

## 📝 Exercices

### Exercice 1 (Simple) : CurrencyConverter
- **Objectif** : Créer un service `CurrencyConverter` qui prend une `Money` et une devise cible.

### Exercice 2 (Intermédiaire) : FeeCalculator
- **Objectif** : Créer un service qui calcule les frais de transfert (ex: 1% du montant).

### Exercice 3 (Avancé) : FraudDetector
- **Objectif** : Créer un service qui analyse un `Wallet` et bloque le transfert si plus de 3 transactions ont eu lieu en moins de 1 minute.