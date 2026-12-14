import java.util.Locale;

public class Lab02 {
    public static void main(String[] args) {
        System.out.printf(Locale.US, "Завдання 10: y = %.12f%n", task10());
        System.out.printf(Locale.US, "Завдання 11: y = %.12f%n", task11());
        System.out.printf(Locale.US, "Завдання 12: y = %.12f%n", task12());
    }

    private static double task10() {
        double a = 1.27;
        double b = 10.99;
        double c = 2.73;
        double d = 25.32;

        return Math.pow(a, b) / Math.sinh(Math.abs(b))
                + 4.0 * Math.log(c) / Math.pow(d, 1.0 / 4.0);
    }

    private static double task11() {
        double a = 0.478;
        double b = -1.26;
        double c = 2.68;
        double d = 18.24;

        return 9.0 * Math.asin(a) / Math.cos(Math.sqrt(Math.abs(b)))
                + Math.pow(2.43, d)
                + Math.log(c);
    }

    private static double task12() {
        double a = 1.478;
        double b = 9.26;
        double c = 0.68;
        double d = 2.24;

        return 6.0 * Math.pow(Math.sin(Math.abs(2.0 * a)), Math.log10(b))
                + Math.sqrt(c * Math.cosh(-d));
    }
}
