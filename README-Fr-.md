# Lab Big Data – Apache Spark (Scala)

Travaux pratiques réalisés en **2021–2022** dans le cadre du module **Big Data** du **Master Informatique Décisionnelle et Vision Intelligente** (Faculté des Sciences Dhar El Mahraz, Fès), sous l'encadrement de Pr. Noura Aherrahrou.

L'objectif est d'utiliser **Apache Spark** (RDD, `map`, `reduceByKey`) pour traiter des données textuelles et génomiques, en particulier le génome de la bactérie **Escherichia coli**.

📄 **Le compte rendu complet (en français), avec les explications, les fichiers utilisés et les captures d'exécution, se trouve dans le fichier `Nabil Elyounoussi.pdf`.** Je vous conseille de le lire en premier.

## Contenu

| Dossier | Exercice |
|---------|----------|
| `exo 4 serie 1 (palindrome)` | Détecter et compter les palindromes d'un fichier texte |
| `exo1 serie2` | Compter le nombre de A, T, C et G dans le génome d'E. coli |
| `exo2 serie2` | Trouver le nombre et la position de chaque triplet de nucléotides (codon) |
| `exo3 serie2` | Détecter les réplications causées par un virus (AAA, TTT, CCCC, GGGG) : nombre et positions |

Chaque dossier contient le code Scala de l'exercice (fichier `.txt`).

## Utilisation

1. Installer **Apache Spark** et lancer le shell Spark :
   ```
   spark-shell
   ```
2. Passer en mode collage pour pouvoir coller plusieurs lignes à la fois :
   ```
   :paste
   ```
3. Ouvrir le fichier `.txt` de l'exercice, **modifier le chemin du fichier d'entrée** (ligne `val filename = "C:/spark/..."`) pour qu'il pointe vers votre propre fichier, puis copier-coller tout le code dans le shell.
4. Appuyer sur **Ctrl + D** pour exécuter. Les résultats s'affichent directement dans la console.

**Remarque :** pour les exercices sur les positions, la séquence ADN doit être sur **une seule ligne** dans le fichier d'entrée (voir le compte rendu).

## Technologies

Apache Spark · Scala · RDD

## Auteur

**Nabil El Younoussi** – [LinkedIn](https://www.linkedin.com/in/nabil-el-younoussi-5384b6238/)
