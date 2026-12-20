import java.util.Scanner;

public class BasicSyntaxTask1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите ваш доход за месяц:");
        double income = scanner.nextDouble();
        double tax = 0;
        double result = 0;

        if (income <= 100000) {
            tax = income * 0.13;
            result = income - tax;
            System.out.println("Итоговая сумма с вычетом налога: " + result);
        } else if (income > 100000 && income <= 1000000) {
            tax = income * 0.18;
            result = income - tax;
            System.out.println("Итоговая сумма с вычетом налога: " + result);
        } else {
            tax = income * 0.25;
            result = income - tax;
            System.out.println("Итоговая сумма с вычетом налога: " + result);
        }
    }
}


