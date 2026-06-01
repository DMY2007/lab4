package lab4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== LR4: Generics, Variant 8 =====\n");

        demoBox();
        demoPair();
        demoPrintArray();
        demoGenericMethodMax();
        demoNumericStats();
        demoWildcards();
        demoCompileTimeSafety();
        demoTypeErasure();

        System.out.println("\n===== Program finished =====");
    }

    private static void demoBox() {
        System.out.println("1) Generic class Box<T>");

        Box<Long> box = new Box<>();
        box.setValue(2000L);

        System.out.println(" " + box);
        System.out.println(" box.getValue() = " + box.getValue());


        System.out.println();
    }

    private static void demoPair() {
        System.out.println("2) Generic class Pair<K, V>");

        Pair<Integer, Double> pair = new Pair<>(20, 95.5);

        System.out.println(" " + pair);
        System.out.println(" pair.getKey() = " + pair.getKey());
        System.out.println(" pair.getValue() = " + pair.getValue());

        // Pair<Integer, Double> wrongPair = new Pair<>(99.9, 20);
        // compile-time error: K має бути Integer, V має бути Double

        System.out.println();
    }

    private static void demoPrintArray() {
        System.out.println("3) Generic method printArray(T[])");

        Long[] array = {100L, 200L, 300L, 400L};

        Utils.printArray(array);

        System.out.println();
    }

    private static void demoGenericMethodMax() {
        System.out.println("4) Generic method with bounded type");

        List<Long> values = Arrays.asList(12L, 45L, 7L, 100L);
        Long max = Utils.max(values);

        System.out.println(" values = " + values);
        System.out.println(" max = " + max);

        System.out.println();
    }

    private static void demoNumericStats() {
        System.out.println("5) Bounded generic class NumericStats<T extends Number>");

        Float[] numbers = {10.5F, 2.5F, 7.0F, 4.0F};
        NumericStats<Float> stats = new NumericStats<>(numbers);

        System.out.println(" numbers = " + Arrays.toString(numbers));
        System.out.println(" sum = " + stats.sum());
        System.out.println(" average = " + stats.average());
        System.out.println(" min = " + stats.min());
        System.out.println(" max = " + stats.max());

        // NumericStats<String> wrongStats;
        // compile-time error: String не наслідує Number

        System.out.println();
    }

    private static void demoWildcards() {
        System.out.println("6) Wildcards: ?, ? extends, ? super");

        List<String> words = Arrays.asList("Java", "Generics", "Variant 8");
        WildcardDemo.printList(words);

        System.out.println();

        List<Long> longNumbers = Arrays.asList(1L, 2L, 3L, 4L);
        WildcardDemo.sumNumbers(longNumbers);

        System.out.println();

        List<Number> target = new ArrayList<>();
        WildcardDemo.addNumbers(target);

        System.out.println();
    }

    private static void demoCompileTimeSafety() {
        System.out.println("7) Compile-time type safety");

        Box<Long> box = new Box<>(123L);
        System.out.println(" Box<Long> created: " + box);

        // box.setValue(12.5);
        // compile-time error: Double не можна записати в Box<Long>

        Pair<Integer, Double> pair = new Pair<>(20, 88.8);
        System.out.println(" Pair<Integer, Double> created: " + pair);

        // Pair<Integer, Double> invalidPair = new Pair<>("key", "value");
        // compile-time error: неправильні типи K та V

        List<Long> list = new ArrayList<>();
        list.add(10L);
        list.add(20L);

        // list.add("text");
        // compile-time error: List<Long> не приймає String

        System.out.println(" List<Long> = " + list);
        System.out.println(" Incorrect types are rejected before program execution.");

        System.out.println();
    }

    private static void demoTypeErasure() {
        System.out.println("8) Type erasure");

        ErasureDemo.run();
    }
}