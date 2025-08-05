import java.util.Scanner;

public class IT25100230Lab5Q3 {
    public static void main(String[] args) {

        // Constants
        final double ROOM_CHARGE_PER_DAY = 48000.00;
        final double DISCOUNT_3_TO_4_DAYS = 0.10;
        final double DISCOUNT_5_OR_MORE_DAYS = 0.20;

        int start_date, end_date, number_of_days_reserved;
        double discount_amount, total_amount_before_discount, total_amount, discount_rate = 0;

        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Enter Start Date (1-31): ");
        start_date = input.nextInt();

        System.out.print("Enter End Date (1-31): ");
        end_date = input.nextInt();

        // Validation 1: Date range
        if (start_date < 1 || start_date > 31 || end_date < 1 || end_date > 31) {
            System.out.println("Error: Days must be between 1 and 31");
            return;
        }

        // Validation 2: Start must be before End
        if (start_date >= end_date) {
            System.out.println("Error: Start Date must be less than End Date");
            return;
        }

        // Calculate number of days reserved
        number_of_days_reserved = end_date - start_date;

        // Determine discount rate
        if (number_of_days_reserved >= 3 && number_of_days_reserved <= 4) {
            discount_rate = DISCOUNT_3_TO_4_DAYS;
        } else if (number_of_days_reserved >= 5) {
            discount_rate = DISCOUNT_5_OR_MORE_DAYS;
        }

        // Calculate totals
        total_amount_before_discount = number_of_days_reserved * ROOM_CHARGE_PER_DAY;
        discount_amount = total_amount_before_discount * discount_rate;
        total_amount = total_amount_before_discount - discount_amount;

        // Output
        System.out.println();
        System.out.println("Room Charge Per Day: Rs. " + ROOM_CHARGE_PER_DAY);
        System.out.println("Number of Days Reserved: " + number_of_days_reserved);
        System.out.println("Total Amount to be Paid: Rs. " + total_amount);

        input.close();
    }
}
