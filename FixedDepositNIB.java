import java.util.Scanner;

public class FixedDepositNIB {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         boolean a = true;
        while (a) {
            System.out.print("Enter principal amount (>=1000) ");
            double P = input.nextDouble();
            if (P < 1000) break;
            System.out.print("Enter annual interest rate (8–12)");
            double annualRate = input.nextDouble();
            System.out.print("Enter duration in years (1–5) ");
            int years = input.nextInt();
            double monthlyRate = annualRate / 100 / 12;
            int months = years * 12;
            double maturityAmount = P * Math.pow((1 + monthlyRate), months);
            double feeRate = 0.005;
            double fee = maturityAmount * feeRate;
            double finalAmount = maturityAmount - fee;
            System.out.println("Maturity Amount: " + maturityAmount);
            System.out.println("Processing Fee: " + fee);
            System.out.println("Final Amount Received: " + finalAmount);
            System.out.println();
            System.out.print("Do another FixedDeposit? (yes/no): ");
            String ch = input.next();
            if (ch.equalsIgnoreCase("yes")) {
            a = true;  
            } else {
           a = false;
           }
        }
    }
    }