public class FloatHashTable {
    static class Entry {
        double key;
        String value;
        Entry next;

        Entry(double key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private Entry[] table;
    private int capacity;

    public FloatHashTable(int capacity) {
        this.capacity = capacity;
        this.table = new Entry[capacity];
    }

    private int hash(double key) {
        // Приведение к int и взятие по модулю
        long bits = Double.doubleToLongBits(key);
        int hash = (int) (bits ^ (bits >>> 32));
        return Math.abs(hash) % capacity;
    }

    public void add(double key, String value) {
        int index = hash(key);
        Entry newEntry = new Entry(key, value);

        if (table[index] == null) {
            table[index] = newEntry;
        } else {
            Entry current = table[index];
            while (current.next != null) {
                if (current.key == key) {
                    current.value = value;
                    return;
                }
                current = current.next;
            }
            current.next = newEntry;
        }
    }

    public String lookup(double key) {
        int index = hash(key);
        Entry current = table[index];
        while (current != null) {
            if (current.key == key)
                return current.value;
            current = current.next;
        }
        return null;
    }

    public static void main(String[] args) {
        FloatHashTable table = new FloatHashTable(10);
        table.add(3.14, "Число Пи");
        table.add(2.71, "Число Эйлера");
        table.add(1.61, "Золотое сечение");

        System.out.println("Поиск 3.14: " + table.lookup(3.14));
        System.out.println("Поиск 2.71: " + table.lookup(2.71));
        System.out.println("Поиск 9.99: " + table.lookup(9.99));
    }
}
