# TP2 - Tests unitaires avec mocks (solution)

Ce dossier contient une solution complete du TP2 en Java (JUnit 4, Mockito, PowerMock). Tout est ecrit en francais et suit les consignes des deux PDFs.

## Structure
- `src/main/java/tp2/I.java` : interface I demandee
- `src/main/java/tp2/A.java` : classe A
- `src/main/java/tp2/C.java` : classe C (statique et final)
- `src/main/java/tp2/Argent.java` : valeur monetaire
- `src/main/java/tp2/ConvertisseurTaux.java` : dependance injectable (refactor pour testabilite)
- `src/main/java/tp2/TauxDeChange.java` : version statique
- `src/main/java/tp2/SommeArgents.java` : classe a tester (TP1 adapte)

- `src/test/java/tp2/InterfaceIMockTest.java` : mocks sur l'interface I (toutes les demandes a.)
- `src/test/java/tp2/ASpyTest.java` : spy sur A (demandes b.)
- `src/test/java/tp2/CTestPowerMock.java` : mocks sur C (statique/final) avec PowerMock (demandes c.)
- `src/test/java/tp2/SommeArgentsTest.java` : application sur SommeArgents (Mockito + PowerMock)

## Execution des tests
Depuis ce dossier :

```
mvn test
```

## Notes
- La classe `SommeArgents` est refactorisee avec une dependance `ConvertisseurTaux` pour faciliter les tests unitaires sans s'appuyer sur du statique.
- Un test illustre quand meme le mock statique de `TauxDeChange` avec PowerMock, pour montrer la situation artificielle demandee.
- Si vous suivez la configuration Eclipse des PDFs, telechargez `powermock-mockito2-junit-1.7.1.zip` depuis le lien indique et ajoutez tous les JARs du zip au build path du projet.
- Pour Maven, les versions sont alignees sur les PDFs : Mockito 2.2.29 et PowerMock 1.7.1. Le second PDF mentionne `mockito-all 1.9.5` en exemple historique ; ici on utilise Mockito 2 car PowerMock Mockito2 est requis pour les mocks statiques/finals.
- Sur les JDK recents, l'option Surefire `--add-opens` est activee automatiquement (profil `jdk9plus-opens`) pour permettre a PowerMock/Mockito d'utiliser la reflexion. Pour rester au plus proche des PDFs, vous pouvez executer les tests avec Java 8.
