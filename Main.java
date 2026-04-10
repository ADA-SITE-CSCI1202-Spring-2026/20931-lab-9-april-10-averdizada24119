//-------------testing pair

public class Main {
    public static void main(String[] args) {

        //String and Integer
        Pair<String, Integer> p1 = new Pair<>("Age", 20);
        System.out.println(p1);

        // Integer and Double
        Pair<Integer, Double> p2 = new Pair<>(1, 99.5);
        System.out.println(p2);

        // Modify values
        p1.setValue(21);
        System.out.println("Updated: " + p1);

        // Access values
        String key = p1.getKey();
        Integer value = p1.getValue();

        System.out.println("Key: " + key + ", Value: " + value);
    }
}