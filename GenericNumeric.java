public class GenericNumeric<T extends Number> {

    private T value;

    // Constructor
    public GenericNumeric(T value) {
        this.value = value;
    }

    // Getter
    public T getValue() {
        return value;
    }

    // (b)
    public double getReciprocal() {
        double d = value.doubleValue();
        if (d == 0) {
            throw new ArithmeticException("Cannot compute reciprocal of zero.");
        }
        return 1.0 / d;
    }

    // (c)
    public double getFractionalPart() {
        double d = value.doubleValue();
        return Math.abs(d) - Math.floor(Math.abs(d));
    }

    // (d)
    public boolean absoluteEquals(GenericNumeric<?> other) {
        double thisAbs  = Math.abs(this.value.doubleValue());
        double otherAbs = Math.abs(other.getValue().doubleValue());
        final double EPSILON = 1e-9;
        return Math.abs(thisAbs - otherAbs) < EPSILON;
    }

    @Override
    public String toString() {
        return "GenericNumeric[" + value + "]";
    }


    //--------------------Test
    public static void main(String[] args) {
        System.out.println("------(b) Reciprocal");

        GenericNumeric<Integer> intNum = new GenericNumeric<>(4); //0.25
        System.out.printf("  Reciprocal of %-8s is %.6f%n",
                intNum.getValue(), intNum.getReciprocal()); 

        GenericNumeric<Double> dblNum = new GenericNumeric<>(2.5); //0.4
        System.out.printf("  Reciprocal of %-8s is %.6f%n",
                dblNum.getValue(), dblNum.getReciprocal());

        GenericNumeric<Float> fltNum = new GenericNumeric<>(5.0f); //0.2
        System.out.printf("  Reciprocal of %-8s is %.6f%n",
                fltNum.getValue(), fltNum.getReciprocal());

        try {
            GenericNumeric<Integer> zero = new GenericNumeric<>(0); //error
            zero.getReciprocal();
        } catch (ArithmeticException e) {
            System.out.println("  Reciprocal of 0 " + e.getMessage());
        }

    
        System.out.println("\n------(c) Fractional part");

        GenericNumeric<Double> d1 = new GenericNumeric<>(9.76);// 0.76
        System.out.printf("  Fractional part of %-8s is %.6f%n",
                d1.getValue(), d1.getFractionalPart());         

        GenericNumeric<Double> d2 = new GenericNumeric<>(-3.25); //0.25
        System.out.printf("  Fractional part of %-8s is %.6f%n",
                d2.getValue(), d2.getFractionalPart()); 

        GenericNumeric<Float> d3 = new GenericNumeric<>(100.99f); //0.99
        System.out.printf("  Fractional part of %-8s is %.6f%n",
                d3.getValue(), d3.getFractionalPart());        

        GenericNumeric<Integer> d4 = new GenericNumeric<>(7); //0
        System.out.printf("  Fractional part of %-8s is %.6f%n",
                d4.getValue(), d4.getFractionalPart());


        System.out.println("\n------(d) Absolute equality");

        GenericNumeric<Double> dPos = new GenericNumeric<>( 3.14);
        GenericNumeric<Double> dNeg = new GenericNumeric<>(-3.14);
        GenericNumeric<Float>  fPos = new GenericNumeric<>( 3.14f);
        GenericNumeric<Double> dDiff = new GenericNumeric<>(2.71);

        System.out.printf("  |%.2f| == |%.2f| %b%n",
                dPos.getValue(), dNeg.getValue(),
                dPos.absoluteEquals(dNeg));       // true

        System.out.printf("  |%.2f| == |%.2ff| %b%n",
                dPos.getValue(), fPos.getValue(),
                dPos.absoluteEquals(fPos));       // true

        System.out.printf("  |%.2f| == |%.2f| %b%n",
                dPos.getValue(), dDiff.getValue(),
                dPos.absoluteEquals(dDiff));      // false

        GenericNumeric<Integer> i1 = new GenericNumeric<>(-5);
        GenericNumeric<Long>    l1 = new GenericNumeric<>(5L);
        System.out.printf("  |%d|    == |%d| %b%n",
                i1.getValue(), l1.getValue(),
                i1.absoluteEquals(l1));           // true
    }
}
