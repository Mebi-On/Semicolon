import java.util.List;

public class ListLesson {

    public static void addElement(List<Integer> list, int number) {
        list.add(number);
    }

    public static Integer getElement(List<Integer> list, int index) {
        if (index < 0 || index >= list.size()) {
            return null;
        }
        return list.get(index);
    }

    public static void removeElement(List<Integer> list, int index) {
        if (index >= 0 && index < list.size()) {
            list.remove(index);
        }
    }

    public static boolean containsElement(List<Integer> list, int number) {
        return list.contains(number);
    }

    public static void printList(List<Integer> list) {
        for (int num : list) {
            System.out.println(num);
        }
    }
}
