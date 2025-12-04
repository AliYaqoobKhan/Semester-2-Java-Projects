import java.util.*;

public class BisectionMethod {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your equation (e.g., x^2+3x-5):");
        String equation = scanner.nextLine().replaceAll("\\s+", "");

        System.out.print("Enter lower bound (a): ");
        double lowerBound = scanner.nextDouble();

        System.out.print("Enter upper bound (b): ");
        double upperBound = scanner.nextDouble();

        double tolerance = 0.001;
        double midpoint = 0;

        while (true) {
            midpoint = (lowerBound + upperBound) / 2;

            double fLower = evaluateEquation(equation, lowerBound);
            double fUpper = evaluateEquation(equation, upperBound);
            double fMid = evaluateEquation(equation, midpoint);

            if (Math.abs(fMid) < tolerance) {
                System.out.println("\nRoot found near: " + midpoint);
                System.out.println("f(x) = " + fMid);
                break;
            }

            if (fLower * fMid < 0) {
                upperBound = midpoint;
            } else {
                lowerBound = midpoint;
            }
        }

        scanner.close();
    }

    static double evaluateEquation(String equation, double x) {
        double result = 0;
        String[] terms = equation.split("(?=[+-])");

        for (String term : terms) {
            term = term.trim();
            double value;

            if (term.contains("x^")) {
                String coeff = term.substring(0, term.indexOf("x"));
                double coefficient = coeff.equals("") || coeff.equals("+") ? 1 :
                                     coeff.equals("-") ? -1 : Double.parseDouble(coeff);
                int power = Integer.parseInt(term.substring(term.indexOf("^") + 1));
                value = coefficient * Math.pow(x, power);
            }
            else if (term.contains("x")) {
                String coeff = term.substring(0, term.indexOf("x"));
                double coefficient = coeff.equals("") || coeff.equals("+") ? 1 :
                                     coeff.equals("-") ? -1 : Double.parseDouble(coeff);
                value = coefficient * x;
            }
            else {
                value = Double.parseDouble(term);
            }

            result += value;
        }

        return result;
    }
}
