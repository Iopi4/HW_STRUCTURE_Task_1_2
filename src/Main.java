import java.util.Scanner;
import ru.netology.service.CustomsService;

public class Main {
    public static void main (String[] args){
        System.out.println("Калькулятор расчёта пошлины для провоза товара");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите цену товара (в руб.): ");
        int valuePrice = scanner.nextInt();
        System.out.println("Введите вес товара (в кг.): ");
        int valueWeight = scanner.nextInt();
        int dutyCalculate = CustomsService.calculateCustoms(valuePrice, valueWeight);
        System.out.println("Размер пошлины (в руб.) составит: " + dutyCalculate);
    }
}
