# Étude Comparative : Architecture Classique vs DDD

## 📑 Introduction
L'objectif est d'implémenter la même règle métier : **"Effectuer un transfert avec 1% de frais et vérifier le plafond journalier"**.

---

## 📊 Tableau Comparatif

| Caractéristique | Approche Layered (Classique) | Approche DDD / Hexagonale |
| :--- | :--- | :--- |
| **Modèle** | **Anémique** (Simple sac de données) | **Riche** (Données + Comportement) |
| **Logique Métier** | Dans le **Service** (souvent "God Service") | Dans l'**Agrégat** (Encapsulée) |
| **Validation** | Éparpillée (Controller, Service, DB) | Centralisée dans l'objet (Constructor/Methods) |
| **Effets de bord** | **Couplage fort** (Appel direct SMS/Email) | **Découplage** (Via Domain Events) |
| **Testabilité** | Difficile (nécessite des Mocks partout) | Facile (Simple test unitaire Java pur) |
| **Lisibilité** | Technique (setters, getters, flux SQL) | Métier (Langage Ubiquitaire) |
| **Évolutivité** | Risquée (effets de bord fréquents) | Sécurisée (Invariants protégés) |

---

## 🧐 Analyse des points critiques

### 1. La Protection des Données
Dans l'approche **Layered**, n'importe quel développeur peut faire `wallet.setBalance(new BigDecimal("-100"))` de n'importe où dans le code. Rien n'empêche un état incohérent.
Dans le **DDD**, le champ `balance` est privé et il n'y a **pas de setter**. La seule façon de modifier le solde est la méthode `debit()` qui vérifie les règles.

### 2. La Fuite de Logique
Dans l'approche **Layered**, si vous devez modifier le calcul des frais, vous devez chercher dans tous les `Services` qui manipulent les comptes. 
Dans le **DDD**, le calcul est à un seul endroit : dans l'objet `Wallet` ou un `DomainService` dédié.

### 3. La gestion des Notifications (Effets de bord)
- **Classique** : Le `WalletService` doit maintenant dépendre d'un `SmsService`. Si demain on veut ajouter une notification Push ou un email, on doit encore modifier le service métier. C'est le principe du "Code Spaghetti".
- **DDD** : Le `Wallet` dit simplement : *"J'ai fini mon transfert, voici l'événement"*. Une couche externe s'occupe d'écouter cet événement. Le cœur métier reste propre et stable.