import java.util.Scanner;
class tax_calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your income (in Lakhs): ");
        float income = sc.nextFloat();

        if (income <= 12.0f) {
            System.out.println("You are exempted from paying tax (rebate up to 12L)");
        } else if (income >= 12.1f && income < 16.0f) {
            double tax1 = 0.15 * (income - 12.0f) * 100000;
            System.out.print("You have to pay a tax of ₹"+tax1);
        } else if (income >= 16.1f && income < 20.0f) {
            double tax2 = 0.2 * (income - 12.0f) * 100000;
            System.out.print("You have to pay a tax of ₹"+ tax2);
        } else if (income >= 20.1f && income < 24.0f) {
            double tax3 = 0.25 * (income - 12.0f) * 100000;
            System.out.print("You have to pay a tax of ₹"+ tax3);
        } else if (income > 24.1f) {
            double tax4 = 0.30 * (income - 12.0f) * 100000;
            System.out.print("You have to pay a tax of ₹"+ tax4);
        } else {
            System.out.println("No slab implemented yet");
        }
    }
}
