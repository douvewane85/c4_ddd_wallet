# Module 03 : Aggregates (Agrégats)

## 💡 Concept
Un **Agrégat** est un groupe d'objets (Entités et VO) qui sont liés par une logique métier commune.
Il y a toujours une entité racine appelée **Aggregate Root**.

### ✅ Les 3 règles d'or
1. **Accès unique** : On ne modifie jamais un objet interne de l'agrégat directement depuis l'extérieur. On passe obligatoirement par l'Aggregate Root.
2. **Invariants** : L'Aggregate Root est responsable de garantir que les règles métier sont respectées à tout moment.
3. **Transactionnalité** : On modifie un seul agrégat par transaction.

---

## 🛠️ Exemple : Wallet (Aggregate Root)
Le `Wallet` contient une liste de `Transactions` et un `Balance`. Si on veut ajouter une transaction, c'est le `Wallet` qui vérifie si le solde est suffisant.

```java
public class Wallet {
    private final WalletId id;
    private Money balance;
    private final List<Transaction> transactions = new ArrayList<>();

    // Seule méthode autorisée pour modifier le solde
    public void credit(Money amount) {
        this.balance = this.balance.add(amount);
        this.transactions.add(new Transaction(amount, TransactionType.CREDIT));
    }
}
```

---

## 📝 Exercices

### Exercice 1 (Simple) : Encapsulation
- **Objectif** : Dans le fichier `exercises/Wallet.java`, rendez la liste des transactions privée et immuable lors de l'exposition (`Collections.unmodifiableList`).

### Exercice 2 (Intermédiaire) : Transfert entre Wallets
- **Objectif** : Implémenter une méthode `debit(Money amount)` qui lance une `InsufficientBalanceException` si le solde est trop bas.

### Exercice 3 (Avancé) : Plafond journalier
- **Objectif** : Intégrer le VO `DailyLimit` dans l'agrégat `Wallet`. 
- **Règle** : Chaque débit doit vérifier que le plafond n'est pas dépassé.