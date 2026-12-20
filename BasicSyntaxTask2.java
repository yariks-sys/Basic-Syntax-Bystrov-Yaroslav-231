import java.util.Scanner;

public class BasicSyntaxTask2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество дней: ");
        int days = scanner.nextInt();

        int dailySaving = 200;
        int total = 0;

        for (int day = 1; day <= days; day++) {
            total += dailySaving;
            System.out.println("День " + day + ". Уже " + total + " рублей.");
        }


    }
}
