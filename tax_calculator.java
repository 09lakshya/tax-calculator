import java.util.Scanner;
class tax_calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your income: ");
        double income = sc.nextDouble();
        double tax = 0;

        if (income <= 1200000) {
            System.out.println("You are exempted from paying tax (rebate up to 12L)");
        } else if (income <= 1600000) {
            tax = 0.15 * (income - 1200000);
        } else if (income <= 2000000) {
            tax = 0.15 * (1600000 - 1200000)
                    + 0.20 * (income - 1600000);
        } else if (income <= 2400000) {
            tax = 0.15 * (1600000 - 1200000)
                    + 0.20 * (2000000 - 1600000)
                    + 0.25 * (income - 2000000);
        } else {
            tax = 0.15 * (1600000 - 1200000)
                    + 0.20 * (2000000 - 1600000)
                    + 0.25 * (2400000 - 2000000)
                    + 0.30 * (income - 2400000);
        }
        if (tax > 0) {
            System.out.println("You have to pay a tax of ₹" + tax);
        }
    }
}
