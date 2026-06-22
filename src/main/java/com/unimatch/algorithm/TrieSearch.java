package com.unimatch.algorithm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Trie Data Structure for university name autocomplete
 * 
 * Why Trie?
 * - O(m) search time where m is prefix length (much faster than O(n*m) linear scan)
 * - Perfect for autocomplete/type-ahead search
 * - Space: O(ALPHABET_SIZE * m * n) where n is number of words
 */
public class TrieSearch {

    /**
     * TrieNode - each node stores children and marks end of word
     */
    private static class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;
        String fullName; // store complete university name at leaf nodes

        public TrieNode() {
            this.children = new HashMap<>();
            this.isEndOfWord = false;
            this.fullName = null;
        }
    }

    private TrieNode root;

    public TrieSearch() {
        this.root = new TrieNode();
    }

    /**
     * Insert a university name into the trie
     * Converts to lowercase for case-insensitive search
     * Time: O(m) where m is the length of the name
     */
    public void insert(String universityName) {
        if (universityName == null || universityName.isEmpty()) return;

        String lower = universityName.toLowerCase().trim();
        TrieNode current = root;

        for (char c : lower.toCharArray()) {
            current.children.putIfAbsent(c, new TrieNode());
            current = current.children.get(c);
        }

        current.isEndOfWord = true;
        current.fullName = universityName; // store original name with proper case
    }

    /**
     * Search for all university names that start with the given prefix
     * Time: O(m + k) where m is prefix length and k is number of results
     */
    public List<String> search(String prefix) {
        List<String> results = new ArrayList<>();
        if (prefix == null || prefix.isEmpty()) return results;

        String lower = prefix.toLowerCase().trim();
        TrieNode current = root;

        // traverse to the prefix node
        for (char c : lower.toCharArray()) {
            if (!current.children.containsKey(c)) {
                return results; // prefix not found
            }
            current = current.children.get(c);
        }

        // collect all words from this node using DFS
        collectAllWords(current, results);
        return results;
    }

    /**
     * DFS helper to collect all complete words from a given node
     */
    private void collectAllWords(TrieNode node, List<String> results) {
        if (node == null) return;

        if (node.isEndOfWord && node.fullName != null) {
            results.add(node.fullName);
        }

        // recursively search all children
        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            collectAllWords(entry.getValue(), results);
        }
    }

    /**
     * Check if an exact university name exists in the trie
     * Time: O(m)
     */
    public boolean contains(String name) {
        if (name == null || name.isEmpty()) return false;

        String lower = name.toLowerCase().trim();
        TrieNode current = root;

        for (char c : lower.toCharArray()) {
            if (!current.children.containsKey(c)) {
                return false;
            }
            current = current.children.get(c);
        }

        return current.isEndOfWord;
    }

    /**
     * Build trie from a list of university names
     * Time: O(n * m) where n is number of names, m is average name length
     */
    public void buildTrie(List<String> universityNames) {
        for (String name : universityNames) {
            insert(name);
        }
        System.out.println("Trie built with " + universityNames.size() + " university names");
    }

    /**
     * Get the total number of words in the trie
     */
    public int size() {
        return countWords(root);
    }

    private int countWords(TrieNode node) {
        if (node == null) return 0;

        int count = node.isEndOfWord ? 1 : 0;
        for (TrieNode child : node.children.values()) {
            count += countWords(child);
        }
        return count;
    }
}
