package lab4;

import java.util.List;

public final class Utils {
    private Utils() {
    }

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.println(" " + element);
        }
    }

    public static <T extends Comparable<? super T>> T max(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List is empty");
        }

        T max = list.get(0);

        for (T element : list) {
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }

        return max;
    }
}