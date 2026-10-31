## Compréhension

1. Eliquer ce qu'est une variable.

> A container, an abstract representation of a memory adress that contains some information.

2. Expliquer en quoi consistent les 3 étapes permettant d'interagir avec une variable :
    - déclaration ;
    - affectation ;
    - utilisation.

> **Declaration** tells the compiler/interpreter about the existence of a variable, which implies
> declaring a type and a name of the variable. Even if the variable exists in memory, it has no
> meaningful type; `null` is assigned by default.

```java
age = 25;
name = "Alice";
isActive = true;
```

> **Affectation** or assignment in English, is when the variable gets the actual value, using `=`
> operator: `var = 20;`. And it can be combined with declaration, or separately.

```java
int age;        // declaration
age = 25;       // affectation (assignment)
```

```java
int age = 25;   // declaration + affectation
```

> And finally, **utilisation** (usage) is when you use it.

```java
System.out.println(age);           // using age
int nextYear = age + 1;            // using age in a calculation
sendGreeting(name);                 // passing name to a method
if (isActive) { /* ... */ }         // using isActive in a condition
```

> To summarize it:

```java
int score;                    // 1. Declaration
score = 100;                  // 2. Affectation (assignment)
System.out.println(score);    // 3. Utilisation (usage)
```

3. Quelles relations de dépendance y a-t-il entre déclaration, affectation et utilisation d'une
variable ?

> Their order matters: declaration must be the first one, since to perform assignment the compiler
> needs to know to which memory adress it is being performed, in other words the variable has to be
> declared before anything can be assignet to it. Same goes for usage, which can be done only after
> the variable exists in memory, thus the order is: Déclaration -> Affectation -> Utilisation.
> Affectation is optional before utilisation, however **utilisation** requires declaration
> (mandatory) and ideally affectation.

## Application

Identier et expliquer les 9 erreurs dans le code suivant (sans le compiler) :

```java
int maVariable1; // declaration of maVariable1
maVariable1 = 42; // assignment of 42 to maVariable1

float maVariable2; // declaration of maVariable2

maVariable3 = 23; // error #1: assignment is being done without declaring first 

int maVariable5 = 5 + maVariable4; // error #2: maVariable4 doesn't exist

int maVariable6 = 18 * maVariable2; // Java does not automatically assign null to 
                                    // primitive types like float. Primitives in Java 
                                    // are uninitialized — they contain whatever garbage 
                                    // data was in that memory location. Using an 
                                    // uninitialized primitive is a compile-time error,
                                    // not just unpredictable behavior. This is an error,
                                    // but for the right reason: you cannot use an 
                                    // uninitialized variable. Error #3

float maVariable2 = 3; // error #4: declaration of the same variable twice in the same scope

float maVariable7 = 21.; // 21.0 == 21., this is correct

int maVariable8; // declaration of maVariable8

int maVariable9 = 18; // declaration and assignment

int maVariable10 = maVariable8; // maVariable8 is an int (primitive type). It is 
                                // uninitialized, not null. `null` only applies 
                                // to objects, not primitives. This is an error, 
                                // but for the right reason: you cannot assign 
                                // an uninitialized primitive. Error #6

int maVariable11 = maVariable9; // declaration and assignment

int maVariable12 = maVariable7 - 2; // 

boolean maVariable13 = false;

int maVariable14 = (maVariable1 + maVariable7) * maVariable13; 
// error #7: you cannot multiply int by boolean: this is a type mismatch error
```
