package assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class CollectionsDemo {
    public static void run() {
        ArrayList<String> names = new ArrayList<>();
        String[] initial = {"A","B","C","D","E","F","G","H","I","J"};
        for (String name : initial) names.add(name);
        names.add("K");
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) System.out.print(iterator.next() + " ");
        System.out.println();
        names.add(2,"Inserted");
        names.remove("A"); names.remove(0);
        names.set(1,"Updated");
        System.out.println("At index 1: " + names.get(1) + ", present: " + (names.get(1) != null));
        System.out.println("Size: " + names.size() + ", contains J: " + names.contains("J"));
        names.clear();
        HashMap<Integer,String> students = new HashMap<>();
        for (int i = 0; i < 10; i++) students.put(i, "Student" + i);
        students.put(10,"Alex");
        System.out.println(students.get(10));
        HashMap<Integer,String> clone = new HashMap<>(students);
        System.out.println(students.containsKey(3) + " " + students.containsValue("Alex")
                + " " + students.isEmpty() + " " + students.size());
        for (Integer key : students.keySet()) System.out.print(key + " ");
        System.out.println();
        for (String value : students.values()) System.out.print(value + " ");
        System.out.println();
        students.remove(10,"Alex");
        HashMap<Integer,String> copy = new HashMap<>();
        copy.putAll(students);
        System.out.println("Copied entries: " + copy.size() + ", clone: " + clone.size());
        HashSet<String> set = new HashSet<>();
        for (String name : initial) set.add(name);
        System.out.println(set.add("K") + " " + set.add("K") + " " + set.contains("A"));
        for (String name : set) System.out.print(name + " ");
        System.out.println();
        HashSet<String> other = new HashSet<>();
        other.add("A"); other.add("Z");
        HashSet<String> union = new HashSet<>(set); union.addAll(other);
        HashSet<String> intersection = new HashSet<>(set); intersection.retainAll(other);
        HashSet<String> difference = new HashSet<>(set); difference.removeAll(other);
        System.out.println("Union " + union.size() + ", intersection " + intersection.size()
                + ", difference " + difference.size());
        set.remove("A"); System.out.println(set.size() + " " + set.isEmpty());
        set.clear(); System.out.println(set.isEmpty());
    }
    public static void main(String[] args) { run(); }
}
