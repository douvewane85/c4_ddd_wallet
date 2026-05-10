# Objectif 
Développer le moteur de transaction d'un portefeuille numérique en respectant scrupuleusement les principes DDD et l'Architecture Hexagonale.

# Spécifications Métier
  1. Gestion des Comptes 
    -Un utilisateur a un Wallet identifié par son numéro de téléphone.
    -Le solde initial est de 0 XOF.
  2. Règles de Transfert
        -Frais : 1% sur chaque transfert.
        -Plafond : Un utilisateur ne peut pas transférer plus de 500 000 XOF par jour.
        -Solde : Le solde ne peut jamais devenir négatif après les frais.

  3. Notifications
    À chaque transfert réussi, un événement TransferCompleted doit être 