package com.unimatch.algorithm;

import com.unimatch.model.Student;
import com.unimatch.model.University;
import com.unimatch.model.MatchResult;
import java.util.ArrayList;
import java.util.List;

/**
 * University Matcher - uses DSA algorithms to find and rank best matches
 * 
 * DSA Algorithms used:
 * 1. Max-Heap (Priority Queue) - for Top-K ranking in O(n log k)
 * 2. Binary Search - for GPA range filtering in O(log n)
 * 3. Merge Sort - for multi-criteria sorting in O(n log n)
 */
public class UniversityMatcher {

    private ScoringEngine scoringEngine;

    public UniversityMatcher() {
        this.scoringEngine = new ScoringEngine();
    }

    // ========================================================
    // PRIORITY QUEUE (MAX-HEAP) - for finding Top-K matches
    // Time: O(n log k) where n = total universities, k = top results
    // Space: O(k)
    // ========================================================

    /**
     * Inner class: Max-Heap implementation for MatchResult objects
     * Used to efficiently find top-K matches without sorting entire list
     */
    private static class MaxHeap {
        private MatchResult[] heap;
        private int size;
        private int capacity;

        public MaxHeap(int capacity) {
            this.capacity = capacity;
            this.heap = new MatchResult[capacity + 1]; // 1-indexed
            this.size = 0;
        }

        // insert a new match result into the heap
        public void insert(MatchResult result) {
            if (size >= capacity) {
                // heap is full - only insert if better than root in min-heap scenario
                // but since we're using max-heap, we just expand
                MatchResult[] newHeap = new MatchResult[capacity * 2 + 1];
                System.arraycopy(heap, 0, newHeap, 0, size + 1);
                heap = newHeap;
                capacity *= 2;
            }
            size++;
            heap[size] = result;
            heapifyUp(size);
        }

        // extract the maximum element (highest score)
        public MatchResult extractMax() {
            if (size == 0) return null;

            MatchResult max = heap[1];
            heap[1] = heap[size];
            size--;
            if (size > 0) {
                heapifyDown(1);
            }
            return max;
        }

        // peek at the maximum without removing
        public MatchResult peek() {
            return size > 0 ? heap[1] : null;
        }

        public int getSize() {
            return size;
        }

        // move element up to maintain heap property
        private void heapifyUp(int index) {
            while (index > 1) {
                int parent = index / 2;
                if (heap[index].getOverallScore() > heap[parent].getOverallScore()) {
                    swap(index, parent);
                    index = parent;
                } else {
                    break;
                }
            }
        }

        // move element down to maintain heap property
        private void heapifyDown(int index) {
            while (2 * index <= size) {
                int left = 2 * index;
                int right = 2 * index + 1;
                int largest = index;

                if (left <= size && heap[left].getOverallScore() > heap[largest].getOverallScore()) {
                    largest = left;
                }
                if (right <= size && heap[right].getOverallScore() > heap[largest].getOverallScore()) {
                    largest = right;
                }

                if (largest != index) {
                    swap(index, largest);
                    index = largest;
                } else {
                    break;
                }
            }
        }

        // swap two elements in the heap
        private void swap(int i, int j) {
            MatchResult temp = heap[i];
            heap[i] = heap[j];
            heap[j] = temp;
        }
    }

    /**
     * Find top-K matches using Priority Queue (Max-Heap)
     * 
     * Algorithm:
     * 1. Score all universities using ScoringEngine
     * 2. Insert all scores into Max-Heap
     * 3. Extract top-K from heap
     * 
     * Time Complexity: O(n log n) for inserts + O(k log n) for extracts = O(n log n)
     * This is more efficient than sorting when k << n
     */
    public List<MatchResult> findTopMatches(Student student, List<University> universities, int topK) {
        System.out.println("Finding top " + topK + " matches for student: " + student.getName());

        // create heap and score all universities
        MaxHeap heap = new MaxHeap(universities.size());

        for (University uni : universities) {
            MatchResult result = scoringEngine.calculateMatch(student, uni);
            heap.insert(result);
        }

        // extract top-K results from heap
        List<MatchResult> topMatches = new ArrayList<>();
        int count = Math.min(topK, heap.getSize());

        for (int i = 0; i < count; i++) {
            MatchResult result = heap.extractMax();
            if (result != null) {
                topMatches.add(result);
            }
        }

        System.out.println("Found " + topMatches.size() + " top matches");
        return topMatches;
    }

    // ========================================================
    // BINARY SEARCH - for filtering universities by GPA range
    // Time: O(log n) for search after O(n log n) sort
    // Space: O(1)
    // ========================================================

    /**
     * Filter universities where student's GPA meets the requirement
     * Uses binary search on a sorted list for efficiency
     */
    public List<University> filterByGPA(List<University> universities, double studentGPA) {
        // first, sort universities by GPA requirement using merge sort
        List<University> sorted = mergeSortUniversities(new ArrayList<>(universities));

        // find the upper bound - universities where requirement <= studentGPA
        int upperIndex = binarySearchUpperBound(sorted, studentGPA);

        // return all universities up to the upper bound
        List<University> filtered = new ArrayList<>();
        for (int i = 0; i <= upperIndex && i < sorted.size(); i++) {
            filtered.add(sorted.get(i));
        }

        System.out.println("Filtered " + filtered.size() + " universities for GPA " + studentGPA);
        return filtered;
    }

    /**
     * Binary search to find the index of the last element <= target
     * O(log n) time complexity
     */
    private int binarySearchUpperBound(List<University> sorted, double target) {
        int left = 0;
        int right = sorted.size() - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // avoid overflow

            if (sorted.get(mid).getGpaRequirement() <= target) {
                result = mid; // this could be our answer
                left = mid + 1; // but look for more on the right
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    /**
     * Binary search for lower bound - finds first element >= target
     * O(log n) time complexity
     */
    private int binarySearchLowerBound(List<University> sorted, double target) {
        int left = 0;
        int right = sorted.size() - 1;
        int result = sorted.size(); // default: not found

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (sorted.get(mid).getGpaRequirement() >= target) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return result;
    }

    // helper: sort universities by GPA requirement
    private List<University> mergeSortUniversities(List<University> list) {
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;
        List<University> left = mergeSortUniversities(new ArrayList<>(list.subList(0, mid)));
        List<University> right = mergeSortUniversities(new ArrayList<>(list.subList(mid, list.size())));

        return mergeUniversities(left, right);
    }

    private List<University> mergeUniversities(List<University> left, List<University> right) {
        List<University> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getGpaRequirement() <= right.get(j).getGpaRequirement()) {
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }
        while (i < left.size()) merged.add(left.get(i++));
        while (j < right.size()) merged.add(right.get(j++));

        return merged;
    }

    // ========================================================
    // MERGE SORT - for multi-criteria result sorting
    // Time: O(n log n) - guaranteed, unlike QuickSort
    // Space: O(n) for temporary arrays
    // ========================================================

    /**
     * Sort match results using Merge Sort (implemented from scratch)
     * Supports sorting by: score, ranking, tuition, acceptance
     * 
     * Why Merge Sort? 
     * - O(n log n) guaranteed (no worst case degradation like QuickSort)
     * - Stable sort (preserves relative order of equal elements)
     */
    public List<MatchResult> sortResults(List<MatchResult> results, String sortBy) {
        if (results == null || results.size() <= 1) return results;
        return mergeSort(new ArrayList<>(results), sortBy);
    }

    private List<MatchResult> mergeSort(List<MatchResult> list, String criteria) {
        // base case
        if (list.size() <= 1) return list;

        // divide
        int mid = list.size() / 2;
        List<MatchResult> left = mergeSort(new ArrayList<>(list.subList(0, mid)), criteria);
        List<MatchResult> right = mergeSort(new ArrayList<>(list.subList(mid, list.size())), criteria);

        // conquer
        return merge(left, right, criteria);
    }

    private List<MatchResult> merge(List<MatchResult> left, List<MatchResult> right, String criteria) {
        List<MatchResult> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (compareResults(left.get(i), right.get(j), criteria) <= 0) {
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }

        // add remaining elements
        while (i < left.size()) merged.add(left.get(i++));
        while (j < right.size()) merged.add(right.get(j++));

        return merged;
    }

    /**
     * Compare two MatchResults based on the given criteria
     * Returns negative if a should come before b
     */
    private int compareResults(MatchResult a, MatchResult b, String criteria) {
        switch (criteria.toLowerCase()) {
            case "score":
                // highest score first (descending)
                return Double.compare(b.getOverallScore(), a.getOverallScore());

            case "ranking":
                // lowest ranking number first (ascending - rank 1 is best)
                return Integer.compare(
                    a.getUniversity().getWorldRanking(),
                    b.getUniversity().getWorldRanking()
                );

            case "tuition":
                // lowest tuition first (ascending)
                return Integer.compare(
                    a.getUniversity().getTuitionFee(),
                    b.getUniversity().getTuitionFee()
                );

            case "acceptance":
                // highest acceptance rate first (descending - easier to get in)
                return Double.compare(
                    b.getUniversity().getAcceptanceRate(),
                    a.getUniversity().getAcceptanceRate()
                );

            default:
                // default: sort by score
                return Double.compare(b.getOverallScore(), a.getOverallScore());
        }
    }
}
