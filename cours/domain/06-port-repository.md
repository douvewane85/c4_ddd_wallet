# Module 06 : Repositories & Factories

## 💡 Concept

### Repositories
Un **Repository** est une interface qui permet de sauvegarder et de récupérer des **Agrégats**. 
*Attention* : On ne crée des Repositories que pour les Aggregate Roots.

### Factories
Une **Factory** encapsule la logique de création complexe d'un agrégat, surtout quand il y a beaucoup d'invariants à vérifier au démarrage.

---

## 🛠️ Exemple : WalletRepository (Interface)
```java
public interface WalletRepository {
    Optional<Wallet> findById(WalletId id);
    void save(Wallet wallet);
}
```

---

## 📝 Exercices

### Exercice 1 (Simple) : Factory
- **Objectif** : Créer une classe `WalletFactory` qui crée un `Wallet` avec un bonus de bienvenue de 500 XOF.

### Exercice 2 (Intermédiaire) : Repository Port
- **Objectif** : Définir l'interface `UserRepository` avec des méthodes pour trouver par téléphone.