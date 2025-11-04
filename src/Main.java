import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите два числа: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.println("Сложение: " + Calculator.add(a, b));
        System.out.println("Вычитание: " + Calculator.subtract(a, b));
        System.out.println("Умножение: " + Calculator.multiply(a, b));
        try {
            System.out.println("Деление: " + Calculator.divide(a, b));
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}