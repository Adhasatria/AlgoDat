package Graph;

import LindkedList.Linkedlist;
import Queue.Queue;

public class NeighborList extends Linkedlist {
    private int size = 0;

    public int size() {
        return size;
    }

    public boolean contains(String target) {
        if (isEmpty() || target == null) {
            return false;
        }

        Queue temp = new Queue();
        boolean found = false;

        while (!isEmpty()) {
            String value = removeFirstValue();
            if (value.equals(target)) {
                found = true;
            }
            temp.enqueue(value);
        }

        while (!temp.isEmpty()) {
            insertValue(temp.dequeue());
        }

        return found;
    }

    public void add(String neighbor) {
        if (neighbor == null || contains(neighbor)) {
            return;
        }
        insertValue(neighbor);
        size++;
    }

    public boolean remove(String target) {
        if (isEmpty() || target == null) {
            return false;
        }

        Queue temp = new Queue();
        boolean removed = false;

        while (!isEmpty()) {
            String value = removeFirstValue();
            if (!removed && value.equals(target)) {
                removed = true;
                size--;
            } else {
                temp.enqueue(value);
            }
        }

        while (!temp.isEmpty()) {
            insertValue(temp.dequeue());
        }

        return removed;
    }

    public String[] toArray() {
        String[] result = new String[size];
        Queue temp = new Queue();
        int index = 0;

        while (!isEmpty()) {
            String value = removeFirstValue();
            result[index++] = value;
            temp.enqueue(value);
        }

        while (!temp.isEmpty()) {
            insertValue(temp.dequeue());
        }

        return result;
    }
}
