# WordNet

## Overview
This project implements the **WordNet** semantic lexicon as a directed graph. Each vertex represents a **synset** (a set of synonymous nouns), and each directed edge represents an **is-a** relationship from a more specific synset (**hyponym**) to a more general synset (**hypernym**).

The resulting graph is a **rooted directed acyclic graph (DAG)** with a single root that is an ancestor of all other synsets.

## Input Files
The program uses two input files:

### `synsets.txt`
Contains all noun synsets in CSV format. Each line includes:
1. Synset ID  
2. Synset nouns (space-separated)  
3. Gloss (definition, ignored in this project)

### `hypernyms.txt`
Contains hypernym relationships. Each line includes:
1. Synset ID  
2. One or more hypernym IDs  

## Implementation
The program:
1. Parses all synsets and stores mappings between:
   - Synset IDs -> synset strings  
   - Nouns -> associated synset IDs  
2. Builds a directed graph using hypernym relationships  
3. Verifies the graph is a rooted DAG:
   - No cycles  
   - Exactly one root  

## Features
- Efficient lookup of all WordNet nouns  
- Check whether a word exists in WordNet  
- Traverse semantic relationships using graph structure  
- Support shortest ancestral path (SAP) operations between synsets  

## Concepts Used
- Directed graphs  
- Graph traversal (BFS/DFS)  
- Rooted DAG validation  
- Hash maps/symbol tables  
- File parsing  

## Purpose
This assignment demonstrates how graph-based data structures can model semantic relationships in natural language and support efficient reasoning about word meaning and hierarchy.