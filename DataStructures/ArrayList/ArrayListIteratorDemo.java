package DataStructures.ArrayList;

import java.util.*;

public class ArrayListIteratorDemo {
    public static void main(String[] args) {
        String[] names = {"Ayush", "Navin", "Anjita"};
        NameContainer container = new NameContainer(names);

        Iterator<String> it = container.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
        /*
        What happens?

        1. container.iterator() calls your overridden iterator() method.
        2. A new NameContainerIterator object is created.
        3. pos initializes to 0.
        4. hasNext() checks pos < size.
        5. next() returns arr[pos++].

        */


        // Enhanced for loop
        for (String name : container) {
            System.out.println(name + ": From for each loop");
        }

        /*
        Java effectively translates this into:

        Iterator<String> it = container.iterator();
        while (it.hasNext()) {
            String name = it.next();
            System.out.println(name + ": From for each loop");
        }

        This creates another NameContainerIterator object.
        Your first iterator has already finished, but the second iterator starts from position 0.
        That is why the enhanced for loop prints all three names again.
        */
    }
}

class NameContainer implements Iterable<String> {

    private String arr[];
    private int size;

    public NameContainer(String[] arr) {
        this.arr = arr;
        this.size = this.arr.length;
    }

    @Override
    public Iterator<String> iterator() {
        return new NameContainerIterator();
    }

    private class NameContainerIterator implements Iterator<String> {
        private int pos = 0;

        @Override
        public boolean hasNext() {
            return pos < size;
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return arr[pos++];
        }
    }
}
