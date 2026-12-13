import java.util.PriorityQueue;

public class hashtab {
    // 1. Реализация хеш-таблицы

    static class Entry {
        String key;
        String value;
        Entry next; //для разрешения коллизий методом цепочек

        public Entry(String key, String value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Entry[] table;
    private int capacity;

    // 1. hashtabInit() - Инициализация таблицы
    public hashtab(int capacity) {
        this.capacity = capacity;
        this.table = new Entry[capacity];
    }

    // 2. hashtabHash() - Хеш-функция
    public int hashtabHash(String key) {
        if (key == null) return 0;
        return Math.abs(key.hashCode()) % capacity;
    }

    // 3. hashtabAdd() - Добавление элемента
    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);
        Entry newEntry = new Entry(key, value);

        if (table[index] == null) {
            table[index] = newEntry;
        } else {
            // Если коллизия, идем по цепочке до конца
            Entry current = table[index];
            while (current.next != null) {
                if (current.key.equals(key)) {
                    current.value = value;
                    return;
                }
                current = current.next;
            }
            // ключ не найден - добавляем в конец цепочки
            current.next = newEntry;
        }
    }

    // 4. hashtabLookup() - Поиск элемента по ключу
    public String hashtabLookup(String key) {
        int index = hashtabHash(key);
        Entry current = table[index];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    // 5. hashtabDelete() - Удаление элемента по ключу
    public void hashtabDelete(String key) {
        int index = hashtabHash(key);
        Entry current = table[index];
        Entry prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    // Вспомогательный метод для вывода всей таблицы (для теста)
    public void printTable() {
        for (int i = 0; i < capacity; i++) {
            if (table[i] != null) {
                System.out.print(i + ": ");
                Entry current = table[i];
                while (current != null) {
                    System.out.print("[" + current.key + " = " + current.value + "] - ");
                    current = current.next;
                }
                System.out.println("null");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("задание 2: Создание словаря из 10 элементов");
        hashtab hashTable = new hashtab(11);

        hashTable.hashtabAdd("Иванов", "1");
        hashTable.hashtabAdd("Петров", "2");
        hashTable.hashtabAdd("Сидоров", "3");
        hashTable.hashtabAdd("Смирнов", "4");
        hashTable.hashtabAdd("Кузнецов", "5");
        hashTable.hashtabAdd("Попов", "6");
        hashTable.hashtabAdd("Васильев", "7");
        hashTable.hashtabAdd("Соколов", "8");
        hashTable.hashtabAdd("Михайлов", "9");
        hashTable.hashtabAdd("Новиков", "0");

        hashTable.printTable();

        System.out.println("Задание 3: Поиск и удаление");
        System.out.println("Ищем 'Кузнецов': " + hashTable.hashtabLookup("Кузнецов"));
        System.out.println("Ищем 'Дмитриев': " + hashTable.hashtabLookup("Дмитриев"));

        System.out.println("Удаляем 'Петров'");
        hashTable.hashtabDelete("Петров");
        System.out.println("Ищем 'Петров' после удаления: " + hashTable.hashtabLookup("Петров"));

    }
}