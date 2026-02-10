# Vickrey Auction - Utilisation

Ce programme simule une vente aux enchères Vickrey (second-price).

---

## Comment utiliser

1. Lancer le programme (`Main.java`).
2. Le programme va demander le **nom de l’article** et son **prix minimum (prix de réserve)**.
3. Ensuite, il demande combien d’enchérisseurs participent et leur **nom**.
4. Pour chaque enchérisseur, il demande s’il veut **ajouter un prix**.
    - Les prix doivent être **supérieurs au prix de réserve**.
    - Chaque enchérisseur peut ajouter plusieurs prix.
5. Une fois toutes les offres saisies, le programme affiche :
    - Le **gagnant** de l’article
    - Le **prix qu’il paie** (la deuxième meilleure offre ≥ prix de réserve)

---

### Exemple rapide

Quel est le nom de l'article ?
Laptop

Quel est le prix de réserve ?
100

Combien d'enchérisseurs ?
2

Nom du 1er enchérisseur ?
Alice

Alice voulez-vous ajouter un prix ? (oui/non)
oui

Alice quel est votre 1er prix ?
120

Voulez-vous ajouter un autre prix ? (oui/non)
non

Nom du 2e enchérisseur ?
Bob

Bob voulez-vous ajouter un prix ? (oui/non)
oui

Bob quel est votre 1er prix ?
130

Voulez-vous ajouter un autre prix ? (oui/non)
non

Le gagnant de l'article Laptop est Bob avec une enchère de 120 €

---

C’est tout ! Il suffit de répondre aux questions et le programme fait le reste.  