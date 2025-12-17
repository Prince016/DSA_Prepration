package Trie;


class Node {

    private Node[] links;
    private int cntEndWith;
    private int cntPrefix;

    public Node() {
        links = new Node[26];
        cntEndWith = 0;
        cntPrefix = 0;
    }

    public boolean containsKey(char ch) {
        return links[ch - 'a'] != null;
    }


    public Node get(char ch) {
        return links[ch - 'a'];
    }


    public void put(char ch, Node node) {
        links[ch - 'a'] = node;
    }


    public void increaseEnd() {
        cntEndWith++;
    }


    public void increasePrefix() {
        cntPrefix++;
    }


    public void deleteEnd() {
        cntEndWith--;
    }


    public void reducePrefix() {
        cntPrefix--;
    }

    public int getEnd() {
        return cntEndWith;
    }

    public int getPrefix() {
        return cntPrefix;
    }

}

class Trie {

    private Node root;

    public Trie() {
        root = new Node();
    }

    public void insert(String word) {
        Node node = root;

        for (char ch : word.toCharArray()) {
            if (!node.containsKey(ch)) {
                node.put(ch, new Node());
            }
            node = node.get(ch);
            node.increasePrefix();
        }

        node.increaseEnd();
    }


    public int countWordsEqualTo(String word) {
        Node node = root;

        for (char ch : word.toCharArray()) {
            if (node.containsKey(ch)) {
                node = node.get(ch);
            } else {
                return 0;
            }
        }
        return node.getEnd();

    }


    public int countWordsStartingWith(String word) {
        Node node = root;

        for (char ch : word.toCharArray()) {
            if (node.containsKey(ch)) {
                node = node.get(ch);
            } else {
                return 0;
            }
        }
        return node.getPrefix();
    }


    public void erase(String word) {
        Node node = root;

        for (char ch : word.toCharArray()) {
            if (node.containsKey(ch)) {
                node = node.get(ch);
                node.reducePrefix();
            } else {
                return;
            }
        }
        node.deleteEnd();
    }

}


public class CountWordEqualTo_CountWordStartingWith {

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("apple");
        System.out.println("Inserting strings 'apple' twice into Trie");
        System.out.println("Count Words Equal to 'apple': " + trie.countWordsEqualTo("apple"));
        System.out.println("Count Words Starting With 'app': " + trie.countWordsStartingWith("app"));
        System.out.println("Erasing word 'apple' from Trie");
        trie.erase("apple");
        System.out.println("Count Words Equal to 'apple': " + trie.countWordsEqualTo("apple"));
        System.out.println("Count Words Starting With 'app': " + trie.countWordsStartingWith("app"));
        System.out.println("Erasing word 'apple' from Trie");
        trie.erase("apple");
        System.out.println("Count Words Starting With 'app': " + trie.countWordsStartingWith("app"));
    }
}
