import java.util.*;

public class Question_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double income = input.nextDouble();
        double baseTax = 0;
        if (income > 300000) {
            baseTax += (Math.min(income, 700000) - 300000) * 0.05;
        }
        if (income > 700000) {
            baseTax += (Math.min(income, 1200000) - 700000) * 0.10;
        }
        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
        }
        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double takeHome = income - totalTax;
        System.out.printf("Base Tax: Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%): Rs %.2f%n", cess);
        System.out.printf("Total Tax: Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home: Rs %.2f%n", takeHome);
    }
}