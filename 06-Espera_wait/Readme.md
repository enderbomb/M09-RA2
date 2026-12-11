# Preguntes

## 1. Per què s'atura l'execució al cap d'un temps?
Arriba un moment en què tots els fils es queden a wait() esperant una plaça. Com que cap fil crida cancelaReserva(), ningú fa el notifyAll() i el programa es queda aturat.

En veritat no ho he pogut comprobar, tinc linux i no sembla aturar-se.

## 2. Què passaria si en lloc d'una probabilitat de 50%-50% fora de 70% (ferReserva)-30% (cancel·lar)? I si foren al revés les probabilitats? → Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos

### 70 % reservar i 30 % cancel·lar

Es fan més reserves i l'esdeveniment està quasi sempre ple, amb molts fils esperant. A la prova hi va haver 33 reserves, 28 cancel·lacions i 12 intents de cancel·lar reserves inexistents.

```java
boolean reserva = random.nextInt(100) < 70;
if (reserva) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

```text
Assistent-4 ha fet una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-2 ha cancel·lat una reserva. Places disponibles: 1
Assistent-6 ha fet una reserva. Places disponibles: 0
```

### 30 % reservar i 70 % cancel·lar

Hi ha més cancel·lacions i quasi sempre queden places lliures. A la prova hi va haver 57 reserves, 52 cancel·lacions i 117 intents de cancel·lar reserves inexistents.

```java
boolean reserva = random.nextInt(100) < 30;
if (reserva) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

```text
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-3 ha fet una reserva. Places disponibles: 3
```

## 3. Per què cal la llista d'assistents?
Amb només el comptador de places no sabem qui té reserva. La llista permet comprovar si un assistent que vol cancel·lar té realment una plaça, i també evita que un mateix assistent reservi més d'una vegada.
