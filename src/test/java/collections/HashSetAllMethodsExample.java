package collections;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetAllMethodsExample {

    public static void main(String[] args) {

        // 1️⃣ Creating HashSet
        HashSet<String> set = new HashSet<>();

        // 2️⃣ add() – Add elements
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");   // Duplicate (will not be added)
        set.add(null);     // Only one null allowed

        System.out.println("After add(): " + set);

        // 3️⃣ size() – Get size
        System.out.println("Size: " + set.size());

        // 4️⃣ contains() – Check element
        System.out.println("Contains Python? " + set.contains("Python"));

        // 5️⃣ remove() – Remove element
        set.remove("C++");
        System.out.println("After remove(): " + set);

        // 6️⃣ isEmpty() – Check if empty
        System.out.println("Is Empty? " + set.isEmpty());

        // 7️⃣ iterator() – Iterate using Iterator
        System.out.println("Using Iterator:");
        Iterator<String> itr = set.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 8️⃣ forEach() – Java 8 feature
        System.out.println("Using forEach:");
        set.forEach(System.out::println);

        // 9️⃣ clone() – Copy HashSet
        HashSet<String> clonedSet = (HashSet<String>) set.clone();
        System.out.println("Cloned Set: " + clonedSet);

        // 🔟 addAll() – Add another collection
        HashSet<String> newSet = new HashSet<>();
        newSet.add("Spring");
        newSet.add("Hibernate");

        set.addAll(newSet);
        System.out.println("After addAll(): " + set);

        // 1️⃣1️⃣ retainAll() – Keep common elements
        HashSet<String> commonSet = new HashSet<>();
        commonSet.add("Java");
        commonSet.add("Spring");

        set.retainAll(commonSet);
        System.out.println("After retainAll(): " + set);

        // 1️⃣2️⃣ removeAll() – Remove common elements
        set.removeAll(commonSet);
        System.out.println("After removeAll(): " + set);

        // 1️⃣3️⃣ clear() – Remove all elements
        set.clear();
        System.out.println("After clear(): " + set);

        // 1️⃣4️⃣ equals() – Compare sets
        HashSet<String> set1 = new HashSet<>();
        HashSet<String> set2 = new HashSet<>();

        set1.add("A");
        set2.add("A");

        System.out.println("set1 equals set2? " + set1.equals(set2));

        // 1️⃣5️⃣ hashCode()
        System.out.println("HashCode of set1: " + set1.hashCode());
    }
}