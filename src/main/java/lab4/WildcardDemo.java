package lab4;

import java.util.List;

public final class WildcardDemo {
    private WildcardDemo() {
    }

    public static void printList(List<?> list) {
        System.out.println("List<?>:");

        for (Object element : list) {
            System.out.println(" " + element);
        }

        // list.add(10L); // compile-time error: тип елемента невідомий
    }

    public static void sumNumbers(List<? extends Number> list) {
        System.out.println("List<? extends Number>:");

        double sum = 0.0;

        for (Number number : list) {
            System.out.println(" " + number);
            sum += number.doubleValue();
        }

        System.out.println(" sum = " + sum);

        // list.add(10L); // compile-time error: список може бути List<Integer>, List<Double> тощо
    }

    public static void addNumbers(List<? super Long> list) {
        System.out.println("List<? super Long>:");

        list.add(10L);
        list.add(20L);
        list.add(30L);

        for (Object element : list) {
            System.out.println(" " + element);
        }
    }
}