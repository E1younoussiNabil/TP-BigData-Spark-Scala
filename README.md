# Lab-BigData-Spark-Scala

> 🇫🇷 **Note:** all the original work (the report, the code comments and the file names) is in **French**. A French version of this README is below.

Lab work completed in **2021–2022** as part of the **Big Data** course of my **Master's degree in Business Intelligence and Intelligent Vision** (*Informatique Décisionnelle et Vision Intelligente*), Faculty of Sciences Dhar El Mahraz, Fès, Morocco, supervised by Pr. Noura Aherrahrou.

The goal is to use **Apache Spark** (RDDs, `map`, `reduceByKey`) to process text and genomic data, in particular the genome of the bacterium **Escherichia coli**.

📄 **The full report (in French), with explanations, input files and execution screenshots, is in `Nabil Elyounoussi.pdf`.** I recommend reading it first.

## Contents

| Folder | Exercise |
|--------|----------|
| `exo 4 serie 1 (palindrome)` | Detect and count the palindromes in a text file |
| `exo1 serie2` | Count the A, T, C and G nucleotides in the E. coli genome |
| `exo2 serie2` | Find the count and positions of every nucleotide triplet (codon) |
| `exo3 serie2` | Detect replications caused by a virus (AAA, TTT, CCCC, GGGG): count and positions |

Each folder contains the Scala code for the exercise (as a `.txt` file).

## How to use

1. Install **Apache Spark** and start the Spark shell:
   ```
   spark-shell
   ```
2. Switch to paste mode so you can paste several lines at once:
   ```
   :paste
   ```
3. Open the exercise's `.txt` file, **change the input file path** (the line `val filename = "C:/spark/..."`) to point to your own file, then copy and paste all the code into the shell.
4. Press **Ctrl + D** to run it. The results are printed in the console.

**Note:** for the exercises that compute positions, the DNA sequence must be on **a single line** in the input file (see the report).

## Technologies

Apache Spark · Scala · RDD

## Author

**Nabil El Younoussi** – [LinkedIn](https://www.linkedin.com/in/nabil-el-younoussi-5384b6238/)
