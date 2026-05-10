import java.util.Set;

public class SetLesson {

    public static void addElement(Set<Integer> set, int number) {
        set.add(number);
    }

    public static void removeElement(Set<Integer> set, int number) {
        set.remove(number);
    }

    public static boolean containsElement(Set<Integer> set, int number) {
        return set.contains(number);
    }

    public static void printSet(Set<Integer> set) {
        for (int num : set) {
            System.out.println(num);
        }
    }
}
