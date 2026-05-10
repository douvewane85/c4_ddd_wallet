# Module 02 : Entities (Entités)

## 💡 Concept
Une **Entité** est un objet qui a une identité unique et continue dans le temps. 
Même si ses propriétés changent (nom, adresse, téléphone), l'entité reste la "même" grâce à son identifiant unique (ID).

### ✅ Propriétés clés
1. **Identité unique** : Généralement un `UUID` ou un ID métier (ex: numéro de compte).
2. **Cycle de vie** : Elle est créée, modifiée, et éventuellement supprimée.
3. **Mutabilité contrôlée** : On modifie ses attributs via des méthodes métier (pas de setters aveugles).

---

## 🛠️ Comparaison : VO vs Entity
| Caractéristique | Value Object | Entité |
| :--- | :--- | :--- |
| **Identité** | Pas d'ID (la valeur est l'ID) | ID unique obligatoire |
| **Égalité** | Basée sur les attributs | Basée sur l'ID uniquement |
| **Mutabilité** | Immuable | Mutable |
| **Exemple** | Argent, Date, Adresse | Utilisateur, Compte, Transaction |

---

## 📝 Exercices

### Exercice 1 (Simple) : Identité Immuable
- **Objectif** : Dans la classe `User.java`, assurez-vous que l'ID ne peut jamais être modifié après la création.
- **Contrainte** : Utilisez `final`.

### Exercice 2 (Intermédiaire) : Comportement Métier
- **Objectif** : Ajouter une méthode `rename(String newFirstName, String newLastName)` à l'entité `User`.
- **Règle** : Les noms ne doivent pas être vides ou null.

### Exercice 3 (Avancé) : Transaction
- **Objectif** : Créer une entité `Transaction` avec :
    - `id` (UUID)
    - `amount` (Money - le VO du module 1)
    - `timestamp` (LocalDateTime)
    - `status` (Enum: PENDING, COMPLETED, FAILED)
- **Règle** : Une transaction complétée ne peut plus changer de statut.