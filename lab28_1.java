import java.util.*;

public class lab28_1 {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("geeks");
        hashSet.add("practice");
        hashSet.add("contribute");
        hashSet.add("ide");

        System.out.println("Исходный HashSet: " + hashSet);

        TreeSet<String> treeSet = new TreeSet<>(hashSet);
        System.out.println("Отсортированный TreeSet: " + treeSet);
    }
}
