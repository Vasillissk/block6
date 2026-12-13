import java.util.*;

public class lab28_2 {
    public static Map<String, String> createMap() {
        Map<String, String> map = new HashMap<>();
        map.put("Иванов_1", "Алексей");
        map.put("Иванов_2", "Петр");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Алексей");
        map.put("Петров", "Алексей");
        return map;
    }

    // Метод для подсчета одинаковых фамилий
    public static int getSameLastNameCount(Map<String, String> map) {
        // Извлекаем все ключи
        List<String> keys = new ArrayList<>(map.keySet());
        // Извлекаем чистые фамилии
        List<String> lastNames = new ArrayList<>();
        for (String key : keys) {
            lastNames.add(key.split("_")[0]);
        }
        // Считаем дубликаты
        Map<String, Integer> counts = new HashMap<>();
        int duplicates = 0;

        for (String name : lastNames) {
            counts.put(name, counts.getOrDefault(name, 0) + 1);
        }

        for (int count : counts.values()) {
            if (count > 1)
                duplicates += count;
        }
        return duplicates;
    }

    // Метод для подсчета одинаковых имен (по значениям)
    public static int getSameFirstNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        int duplicates = 0;

        for (String name : map.values()) {
            counts.put(name, counts.getOrDefault(name, 0) + 1);
        }

        for (int count : counts.values()) {
            if (count > 1)
                duplicates += count;
        }
        return duplicates;
    }

    public static void main(String[] args) {
        Map<String, String> map = createMap();
        System.out.println("Одинаковые имена: " + getSameFirstNameCount(map));
        System.out.println("Одинаковые фамилии: " + getSameLastNameCount(map));
    }
}