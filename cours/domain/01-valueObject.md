# Module 01 : Value Objects (VO)

## 💡 Concept
Un **Value Object** est un objet qui n'a pas d'identité propre. Il est défini uniquement par ses attributs.
Si deux VO ont les mêmes valeurs, ils sont considérés comme identiques.

### ✅ Propriétés clés
1. **Immuabilité** : Une fois créé, il ne change jamais. Pour le modifier, on en crée un nouveau.
2. **Auto-validation** : Il ne peut pas exister dans un état invalide (le constructeur valide les données).
3. **Logique métier riche** : Il contient des méthodes de calcul ou de comparaison.

### ❌ À éviter (Primitive Obsession)
Utiliser des types simples (`String`, `BigDecimal`) pour représenter des concepts complexes (Email, Argent, Téléphone).

---

## 🛠️ Exemple : Money (Java 17 Record)
```java
public record Money(BigDecimal amount, String currency) {
    public Money {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas être négatif");
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("La devise est obligatoire");
        }
    }

    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Devises différentes !");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }
}
```

---

## 📝 Exercices

### Exercice 1 (Simple) : PhoneNumber
- **Objectif** : Créer un Record `PhoneNumber`.
- **Règles** : Doit être immuable. Doit valider que le numéro commence par `+221` et comporte 9 chiffres après le préfixe.
- **Fichier** : `exercises/PhoneNumber.java`

### Exercice 2 (Intermédiaire) : Currency
- **Objectif** : Créer un VO `Currency` qui n'accepte que "XOF", "EUR", "USD".
- **Fichier** : `exercises/Currency.java`

### Exercice 3 (Avancé) : DailyLimit
- **Objectif** : Créer un VO `DailyLimit` (montantMax, montantActuel). Ajouter une méthode `boolean canSpend(Money amount)`.
- **Fichier** : `exercises/DailyLimit.java`