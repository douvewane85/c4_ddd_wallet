# Module 07 : Hexagonal Architecture (Ports & Adapters)

## 💡 Concept
L'architecture hexagonale permet de garder le **Domaine** au centre et isolé de la technologie (Base de données, Framework, API).

### ✅ Les 3 Couches
1. **Domain** : Entités, VO, Agrégats, Interfaces (Ports). **Dépendance : ZÉRO.**
2. **Application** : Use Cases (Services applicatifs). Coordonne le domaine.
3. **Infrastructure** : Implémentation des ports (Adapters JPA, Rest Controllers).

---

## 🛠️ Organisation des Packages
```text
com.dakartech.wallet
├── domain
│   ├── model (Wallet, Money)
│   ├── port (WalletRepository)
├── application
│   ├── usecase (PerformTransferUseCase)
├── infrastructure
│   ├── adapter
│   │   ├── persistence (JpaWalletRepository)
│   │   ├── web (WalletController)
```

---

## 📝 Exercices

### Exercice Pratique
- **Objectif** : Réorganiser les fichiers créés précédemment dans cette structure de dossiers.