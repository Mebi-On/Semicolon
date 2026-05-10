public class MySet<Type> {
    private Object[] set;
    private int size;

    public MySet() {
        set = new Object[16];
        size = 0;
    }

    public boolean add(Type item) {
        if (contains(item)) {
            return false;
        }
        if (size >= set.length / 2) {
            resize();
        }
        int index = getIndex(item);
        set[index] = item;
        size++;
        return true;
    }

    public boolean contains(Type item) {
        int index = getIndex(item);
        return set[index] != null && set[index].equals(item);
    }

    public boolean remove(Type item) {
        int index = getIndex(item);
        if (set[index] != null && set[index].equals(item)) {
            set[index] = null;
            size--;
            return true;
        }
        return false;
    }

    public int size() {
        return size;
    }

    private int getIndex(Type item) {
        if (item == null) return 0;
        return Math.abs(item.hashCode() % set.length);
    }

    private void resize() {
        Object[] old = set;
        set = new Object[set.length + 3];
        size = 0;
        for (Object object : old) {
            if (object != null) {
                add((Type) object);
            }
        }
    }
}