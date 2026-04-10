class NumericFunctions<T extends Number> {
    T num;

    NumericFunctions(T num) {
        this.num = num;
    }

    double reciprocal() {
        return 1 / num.doubleValue();
    }

    double fractionalPart() {
        return num.doubleValue() - num.intValue();
    }

    boolean absEqual(NumericFunctions<?> other) {
        return Math.abs(num.doubleValue()) ==
               Math.abs(other.num.doubleValue());
    }
}

public class Main {
    public static void main(String[] args) {

        NumericFunctions<Integer> iObj = new NumericFunctions<>(5);
        NumericFunctions<Double> dObj = new NumericFunctions<>(9.76);
        NumericFunctions<Float> fObj = new NumericFunctions<>(-5.0f);

        System.out.println("Reciprocal of 5: " + iObj.reciprocal());

        System.out.println("Fractional part of 9.76: " + dObj.fractionalPart());

        if (iObj.absEqual(fObj)) {
            System.out.println("Absolute values are equal");
        } else {
            System.out.println("Absolute values are NOT equal");
        }
    }
}
