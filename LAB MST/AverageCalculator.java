import java.util.*;

public class AverageCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (type 'done' to finish):");

        // Reading integers from user
        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) {
                break;
            }
            try {
                int num = Integer.parseInt(input);
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter an integer or 'done'.");
            }
        }

        try {
            // Check if list is empty to prevent division by zero
            if (numbers.isEmpty()) {
                throw new ArithmeticException("Cannot calculate average of an empty list!");
            }

            int sum = 0;
            for (int num : numbers) {
                sum += num;
            }
            double average = (double) sum / numbers.size();

            System.out.println("Numbers entered: " + numbers);
            System.out.println("Average = " + average);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
