# L1-PRG1 — TD 1 : Variables, Opérateurs, Booléens

**Objectif :** se familiariser avec la notion de variable, son type, sa valeur et les étapes de
déclaration, d'initialisation, d'affectation et d'utilisation.

---

## Exercice 1 : Variables

On considère la suite d'instructions suivante :

```java
int a;          // 1
a = 3;          // 2
a = 42;         // 3
a = 7 - 6;      // 4
a = a + 1;      // 5
int b = 5;      // 6
b = a + b;      // 7
a = b - a;      // 8
b = b - a;      // 9
int c = 12 + b; // 10
```

1. Décrivez après chaque instruction la valeur des différentes variables.

| Ligne | a | b | c |
|------:|---|---|---|
| 1     |   |   |   |
| 2     |   |   |   |
| 3     |   |   |   |
| 4     |   |   |   |
| 5     |   |   |   |
| 6     |   |   |   |
| 7     |   |   |   |
| 8     |   |   |   |
| 9     |   |   |   |
| 10    |   |   |   |

2. Que réalise globalement la suite d'instructions aux lignes 7–8–9 ?

>

3. Proposez une simplification de la suite d'instructions des lignes 7 à 9, excluant toute
opération arithmétique.

>

---

## Exercice 2 : Opérateurs booléens

On définit l'opérateur `op` par :

```
op(a, b) = (a ∧ ¬b) ∨ (¬a ∧ b)
```

1. Déterminez la priorité des opérations, en indiquant de manière explicite à quels opérandes
s'appliquent chacun des opérateurs. Une façon de faire est de placer toutes les parenthèses dans
l'expression définissant l'opérateur `op`.

>

2. Écrivez la table de vérité de l'opérateur `op`.

| a | b | ¬a | ¬b | a ∧ ¬b | ¬a ∧ b | op(a, b) |
|---|---|----|----|--------|--------|----------|
| 0 | 0 | 1 |  1  |        |        |          |
| 0 | 1 |1  |   0 |        |        |          |
| 1 | 0 |  0   | 1   |        |        |          |
| 1 | 1 |   0 |   0 |        |        |          |

3. Montrez que `op(a, b)` est aussi égal à `(a ∨ b) ∧ (¬a ∨ ¬b)`. Cet opérateur est le
OU-exclusif, aussi appelé XOR.

>

4. En Java, déclarez deux variables booléennes `a` et `b`, en initialisant `a` à `false` et `b` à
`true`. Écrivez l'instruction Java qui stocke le résultat du OU-exclusif entre `a` et `b` dans une
variable booléenne `c`.

```java

```

---

## Exercice 3 : Opérateurs, Typage, Valeurs

Nous considérons un ensemble de variables définies et initialisées de la manière suivante :

| Variable | Type      | Valeur |
|----------|-----------|--------|
| i        | `int`     | 50     |
| j        | `int`     | 20     |
| x        | `double`  | 19.0   |
| a        | `boolean` | true   |
| b        | `boolean` | false  |

Pour chaque expression, donnez son type et évaluez-la, en indiquant sa valeur :

1. `i/3`
   > - Type :
   > - Valeur :

2. `x/2`
   > - Type :
   > - Valeur :

3. `(i+j)%4`
   > - Type :
   > - Valeur :

4. `a & b`
   > - Type :
   > - Valeur :

5. `a | b`
   > - Type :
   > - Valeur :

6. `!((a & b) | a)`
   > - Type :
   > - Valeur :

7. `i == j`
   > - Type :
   > - Valeur :

8. `b | (j < i)`
   > - Type :
   > - Valeur :

9. (bonus) `a | (i++ == 3)` — indiquez en plus la nouvelle valeur de `i`
   > - Type :
   > - Valeur :
   > - Nouvelle valeur de i :

10. (bonus) `a || (j++ == 3)` — indiquez en plus la nouvelle valeur de `j`
    > - Type :
    > - Valeur :
    > - Nouvelle valeur de j :

---

## Exercice 4 : Décomposition d'incréments

On considère la suite d'instructions suivante. Ré-écrivez les opérations des lignes indiquées en
les décomposant à l'aide d'une suite d'une ou plusieurs opérations arithmétiques ou d'affectation.
Indiquez ensuite quelles sont les valeurs affichées par les `System.out.println(...)`.

```java
int a = 18;              // 1
int b = 7;               // 2
System.out.println(a);   // 3
System.out.println(b);   // 4

b += 10;                 // 6  — DÉCOMPOSER +=
System.out.println(a);   // 7
System.out.println(b);   // 8

b += a%5;                // 10 — DÉCOMPOSER +=
System.out.println(a);   // 11
System.out.println(b);   // 12

b++;                     // 14 — DÉCOMPOSER LA LIGNE
System.out.println(a);   // 15
System.out.println(b);   // 16

++b;                     // 18 — DÉCOMPOSER LA LIGNE
System.out.println(a);   // 19
System.out.println(b);   // 20

b = a++;                 // 22 — DÉCOMPOSER LA LIGNE
System.out.println(a);   // 23
System.out.println(b);   // 24

b = ++a;                 // 26 — DÉCOMPOSER LA LIGNE
System.out.println(a);   // 27
System.out.println(b);   // 28
```

### Décompositions

- Ligne 6, `b += 10;`
  >
- Ligne 10, `b += a%5;`
  >
- Ligne 14, `b++;`
  >
- Ligne 18, `++b;`
  >
- Ligne 22, `b = a++;`
  >
- Ligne 26, `b = ++a;`
  >

### Valeurs affichées

| Lignes  | a affiché | b affiché |
|---------|-----------|-----------|
| 3–4     |           |           |
| 7–8     |           |           |
| 11–12   |           |           |
| 15–16   |           |           |
| 19–20   |           |           |
| 23–24   |           |           |
| 27–28   |           |           |

---

## Exercice 5 : Utilisation d'incréments

On considère la suite d'instructions suivante. Ré-écrivez les lignes indiquées en les remplaçant à
chaque fois par une seule ligne avec des opérations d'incrément, de pré-incrément ou de
post-incrément.

```java
int a = 18;     // 1
int b = 7;      // 2

b = b - 5;      // 4  — RÉÉCRIRE

b = b * 10;     // 6  — RÉÉCRIRE

b = b - 1;      // 8  — RÉÉCRIRE

a = a + 1;      // 10 — RÉÉCRIRE LES DEUX LIGNES
b = a;          // 11

b = a;          // 13 — RÉÉCRIRE LES DEUX LIGNES
a = a + 1;      // 14
```

- Ligne 4, `b = b - 5;`
  >
- Ligne 6, `b = b * 10;`
  >
- Ligne 8, `b = b - 1;`
  >
- Lignes 10–11
  >
- Lignes 13–14
  >

---

## Exercice 6 : (Bonus) Affectation + Incrément = Danger

*NB : dans le titre de cet exercice, le « + » n'est pas l'opérateur d'incrément, et le « = » n'est
pas l'opérateur d'affectation :-)*

### Partie 1

Reformuler les instructions suivant l'initialisation de `b`, en n'utilisant aucune affectation, et
si besoin, des opérations d'incrément :

```java
int b = 7;  // 1

b = b;      // 3
b = b++;    // 4
b = ++b;    // 5
```

- Ligne 3, `b = b;`
  >
- Ligne 4, `b = b++;`
  >
- Ligne 5, `b = ++b;`
  >

### Partie 2

Remplacer les opérations suivantes par des affectations simples et des expressions arithmétiques
utilisant `b`.

```java
int b = 12;  // 1

b += b++;    // 3
b += ++b;    // 4
```

- Ligne 3, `b += b++;`
  >
- Ligne 4, `b += ++b;`
  >

La version réécrite doit être plus facilement compréhensible. La version initiale et réécrite
peuvent être considérées aussi efficaces l'une que l'autre, pour un langage haut-niveau comme Java.

**⚠ À retenir :** les opérations d'incrément (ou décrément), lorsqu'elles sont utilisées comme
expressions dont on utilise la valeur directement dans une affectation, mènent rapidement à des
programmes difficiles à comprendre et à maintenir, et sont une source de bugs. Il vaut mieux
décomposer en ayant recours à une affectation classique et en utilisant des expressions
arithmétiques explicites.

**Indications :** les instructions d'affectation `x = e` et `x += e` ne sont pas équivalentes :

- Une instruction d'affectation `x = e` :
  1. évalue `e` en une valeur `v` et exécute les effets de bord de `e`, c'est-à-dire les pré- et
     post-incréments qui modifient les valeurs des variables ;
  2. modifie `x` pour lui assigner la valeur `v`.
- Une instruction d'affectation avec incrément `x += e` :
  1. sauvegarde d'abord l'ancienne valeur `oldx` de `x` ;
  2. évalue `e` en une valeur `v` et exécute les effets de bord de `e` ;
  3. modifie `x` pour lui assigner la valeur `oldx + v`.

Ainsi, si `e` a un effet de bord sur `x`, comme par exemple `++x`, cette modification est écrasée
à l'étape actuelle, puisque l'on utilise la valeur `oldx`.

Au final, `b += b++` et `b += ++b` n'aboutissent pas au même résultat.
