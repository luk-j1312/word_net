import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.In;

import java.util.ArrayList;
import java.util.HashMap;

public class WordNet {

    //  synset at given id
    private String[] synsetStrings;

    //  used for sca() and distance(); see object implementation in pt. 2
    //  of assignment
    private ShortestCommonAncestor findSCA;

    //  mapping from nouns to respective IDs
    private HashMap<String, ArrayList<Integer>> nounMap;

    //  constructor takes the name of the two input files
    public WordNet(String synsets, String hypernyms) {
        if (synsets == null || hypernyms == null) {
            throw new IllegalArgumentException("Argument cannot be null.");
        }

        nounMap = new HashMap<String, ArrayList<Integer>>();

        In input = new In(synsets);
        ArrayList<String> synsetList = new ArrayList<String>();

        while (input.hasNextLine()) {
            String currentLine = input.readLine();
            String[] fields = currentLine.split(",");
            int address = Integer.parseInt(fields[0]);
            String currentSynset = fields[1];
            synsetList.add(currentSynset);

            String[] nounsInSynset = currentSynset.split(" ");
            for (String currentNoun : nounsInSynset) {
                if (!nounMap.containsKey(currentNoun)) {
                    nounMap.put(currentNoun, new ArrayList<Integer>());
                }
                nounMap.get(currentNoun).add(address);
            }
        }

        synsetStrings = synsetList.toArray(new String[0]);
        int n = synsetStrings.length;

        Digraph dag = new Digraph(n);
        In hypRead = new In(hypernyms);
        while (hypRead.hasNextLine()) {
            String currentLine = hypRead.readLine();
            String[] fields = currentLine.split(",");
            int address = Integer.parseInt(fields[0]);
            for (int i = 1; i < fields.length; i++) {
                int hypernymAddress = Integer.parseInt(fields[i]);
                dag.addEdge(address, hypernymAddress);
            }
        }

        //  findSCA = new ShortestCommonAncestor...;
    }

    //  the set of all WordNet nouns
    public Iterable<String> nouns() {
        return nounMap.keySet();
    }

    //  is the word a WordNet noun?
    public boolean isNoun(String word) {
        if (word == null) {
            throw new IllegalArgumentException("Argument cannot be null.");
        }

        return nounMap.containsKey(word);
    }

    //  a synset (second field of synsets.txt) that is a shortest common ancestor
    //  of noun1 and noun2 (defined below)
    public String sca(String noun1, String noun2) {
        if (noun1 == null || noun2 == null) {
            throw new IllegalArgumentException("Argument(s) cannot be null.");
        }
        else if (!isNoun(noun1) || !isNoun(noun2)) {
            throw new IllegalArgumentException("Not in the WordNet.");
        }

        ArrayList<Integer> noun1Addresses = nounMap.get(noun1);
        ArrayList<Integer> noun2Addresses = nounMap.get(noun2);
        int ancestorAddress = findSCA.ancestorSubset(noun1Addresses, noun2Addresses);

        return synsetStrings[ancestorAddress];
    }

    //  distance between noun1 and noun2 (defined below)
    public int distance(String noun1, String noun2) {
        //  int dist = 0;
        if (noun1 == null || noun2 == null) {
            throw new IllegalArgumentException("Argument(s) cannot be null.");
        }
        else if (!isNoun(noun1) || !isNoun(noun2)) {
            throw new IllegalArgumentException("Not in the WordNet.");
        }

        ArrayList<Integer> noun1Addresses = nounMap.get(noun1);
        ArrayList<Integer> noun2Addresses = nounMap.get(noun2);

        return findSCA.lengthSubset(noun1Addresses, noun2Addresses);
    }

    //  unit testing
    public static void main(String[] args) {
        return;
    }

}
