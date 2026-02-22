import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.Collection;

public class CollectionPerfomanceTests {
    static final int N = 100_000;
    static final int M = 1_000;

    public static void main(String[] args) {
        int[] values = fillArray(N);
        int[] searchElements = fillArray(M);

        System.out.println("======== ADD ============");
        List<Integer> arrayList = add_ArrayList(values);
        List<Integer> linkedList = add_LinkedList(values);
        Set<Integer> hashSet = add_HashSet(values);
        Set<Integer> linkedHashSet = add_LinkedHashSet(values);
        Set<Integer> treeSet = add_TreeSet(values);

        System.out.println("\n======== CONTAINS ============");
        testContains(arrayList, "ArrayList", searchElements);
        testContains(linkedList, "LinkedList", searchElements);
        testContains(hashSet, "HashSet", searchElements);
        testContains(linkedHashSet, "LinkedHashSet", searchElements);
        testContains(treeSet, "TreeSet", searchElements);

        System.out.println("\n======== ITERATION ============");
        testIteration(arrayList, "ArrayList");
        testIteration(linkedList, "LinkedList");
        testIteration(hashSet, "HashSet");
        testIteration(linkedHashSet, "LinkedHashSet");
        testIteration(treeSet, "TreeSet");

        System.out.println("\n======== REMOVE============");
        testRemove(arrayList, "ArrayList", searchElements);
        testRemove(linkedList, "LinkedList", searchElements);
        testRemove(hashSet, "HashSet", searchElements);
        testRemove(linkedHashSet, "LinkedHashSet", searchElements);
        testRemove(treeSet, "TreeSet", searchElements);
    }

    private static HashSet<Integer> add_HashSet(int[] values) {
        HashSet<Integer> list = new HashSet<>(N);
        long start = System.currentTimeMillis();
        for (Integer i : values) {
            list.add(i);
        }
        System.out.println("Time for fill hash set is " + (System.currentTimeMillis() - start));
        return list;
    }

    private static LinkedHashSet<Integer> add_LinkedHashSet(int[] values) {
        LinkedHashSet<Integer> list = new LinkedHashSet<>(N);
        long start = System.currentTimeMillis();
        for (Integer i : values) {
            list.add(i);
        }
        System.out.println("Time for fill linked hash set is " + (System.currentTimeMillis() - start));
        return list;
    }

    private static TreeSet<Integer> add_TreeSet(int[] values) {
        TreeSet<Integer> list = new TreeSet<>();
        long start = System.currentTimeMillis();
        for (Integer i : values) {
            list.add(i);
        }
        System.out.println("Time for fill tree set is " + (System.currentTimeMillis() - start));
        return list;
    }

    private static LinkedList<Integer> add_LinkedList(int[] values) {
        LinkedList<Integer> list = new LinkedList<>();
        long start = System.currentTimeMillis();
        for (Integer i : values) {
            list.add(i);
        }
        System.out.println("Time for fill linked list is " + (System.currentTimeMillis() - start));
        return list;
    }

    private static ArrayList<Integer> add_ArrayList(int[] values) {
        ArrayList<Integer> list = new ArrayList<>(N);
        long start = System.currentTimeMillis();
        for (Integer i : values) {
            list.add(i);
        }
        System.out.println("Time for fill array list is " + (System.currentTimeMillis() - start));
        return list;
    }

    private static void testContains(Collection<Integer> col, String name, int[] searchValues) {
        long start = System.currentTimeMillis();

        col.contains(searchValues[0]);

        for (int v : searchValues) {
            col.contains(v);
        }

        long end = System.currentTimeMillis();
        System.out.println(name + " search time: " + (end - start));
    }

    private static void testIteration(Collection<Integer> col, String name) {
        long start = System.currentTimeMillis();

        for (Integer i : col) {

        }

        long end = System.currentTimeMillis();
        System.out.println(name + " iteration time: " + (end - start));
    }

    private static void testRemove(Collection<Integer> col, String name, int[] searchValues) {
        long start = System.currentTimeMillis();

        for (int v : searchValues) {
            col.remove(v);
        }

        long end = System.currentTimeMillis();
        System.out.println(name + " remove time: " + (end - start));//
    }

    private static int[] fillArray(int n) {
        int[] arr = new int[n];
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(0, 100_000);
        }
        return arr;
    }
}