import java.util.Map;

public class MapLesson {

    public static void addElement(Map<String, Integer> map, String key, int value) {
        map.put(key, value);
    }

    public static Integer getValue(Map<String, Integer> map, String key) {
        return map.get(key);
    }

    public static void removeElement(Map<String, Integer> map, String key) {
        map.remove(key);
    }

    public static boolean containsKey(Map<String, Integer> map, String key) {
        return map.containsKey(key);
    }

    public static void printMap(Map<String, Integer> map) {
        for (String key : map.keySet()) {
            System.out.println(key + " -> " + map.get(key));
        }
    }
