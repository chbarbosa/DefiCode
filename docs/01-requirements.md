# Exigences

Source : [Énoncé original du défi](../README_ORIGINALE.md)

## Exigences fonctionnelles

- Évaluer une expression mathématique fournie sous forme de texte.
- Prendre en charge les nombres négatifs et décimaux.
- Respecter la priorité des opérateurs.
- Gérer les espaces dans les expressions.
- Gérer la division par zéro.
- Permettre l'extension à de nouveaux opérateurs.

## Questions en attente de clarification

- Type d'application attendu.
- Format des données en entrée et en sortie.
- Résultat attendu de l'expression « 1+1 ».
- Gestion des expressions invalides.
- Précision numérique et règles d'arrondissement.
- Formats numériques français et anglais.
- Délai de réalisation pendant la période des Fêtes.

## Hypothèses provisoires

- L'application expose une API REST.
- L'expression est transmise sous forme de texte.
- Le résultat est retourné comme texte.
- Le point est accepté comme séparateur décimal.
- Une expression invalide retourne une erreur explicite.
- L'expression « 1+1 » retourne 2.

Ces hypothèses seront révisées selon les réponses d'EZO.

## Exigences de qualité

- Simplicité et maintenabilité.
- Extensibilité.
- Tests automatisés.
- Traçabilité des requêtes.
- Documentation des décisions techniques.

## Hors périmètre initial

- Interface graphique.
- Persistance des données.
- Infrastructure infonuagique.
- Authentification.