package lab4;

import java.util.ArrayList;
import java.util.List;

public final class ErasureDemo {
    private ErasureDemo() {
    }

    public static void run() {
        List<String> strings = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();

        strings.add("Java");
        integers.add(20);

        System.out.println("Type erasure demo:");
        System.out.println(" strings.getClass() = " + strings.getClass().getName());
        System.out.println(" integers.getClass() = " + integers.getClass().getName());
        System.out.println(" strings.getClass() == integers.getClass() ? "
                + (strings.getClass() == integers.getClass()));

        // if (strings instanceof List<String>) { }
        // compile-time error: через type erasure не можна перевіряти instanceof List<String>
    }
}