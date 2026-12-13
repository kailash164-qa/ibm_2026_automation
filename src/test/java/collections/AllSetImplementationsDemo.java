package collections;

import java.util.*;
import java.util.concurrent.CopyOnWriteArraySet;

enum Role {
    ADMIN, USER, MANAGER
}

public class AllSetImplementationsDemo {

    public static void main(String[] args) {

        // 1️⃣ HashSet
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("Java");
        hashSet.add("Python");
        hashSet.add("Java");   // Duplicate
        hashSet.add(null);     // Allowed

        System.out.println("HashSet: " + hashSet);


        // 2️⃣ LinkedHashSet
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("A");
        linkedHashSet.add("B");
        linkedHashSet.add("C");

        System.out.println("LinkedHashSet: " + linkedHashSet);


        // 3️⃣ TreeSet
        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(30);

        System.out.println("TreeSet (Sorted): " + treeSet);


        // 4️⃣ EnumSet
        EnumSet<Role> enumSet = EnumSet.of(Role.ADMIN, Role.USER);
        System.out.println("EnumSet: " + enumSet);


        // 5️⃣ CopyOnWriteArraySet
        CopyOnWriteArraySet<String> cowSet = new CopyOnWriteArraySet<>();
        cowSet.add("Thread1");
        cowSet.add("Thread2");
        cowSet.add("Thread1");  // Duplicate ignored

        System.out.println("CopyOnWriteArraySet: " + cowSet);
    }
}
