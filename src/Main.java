import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        System.out.println("Калькулятор расчёта пошлины для провоза товара");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите цену товара (в руб.): ");
        int valuePrice = scanner.nextInt();
        System.out.println("Введите вес товара (в кг.): ");
        int valueWeight = scanner.nextInt();
        int dutyCalculate = calculateCustoms(valuePrice, valueWeight);
        System.out.println("Размер пошлины (в руб.) составит: " + dutyCalculate);
    }
    //Cтатический метод для расчёта пошлины
    public static int calculateCustoms(int price, int weight){
        double dutyPrice = (double) price/100; //Пошлина за цену равна 1 копейка за каждый рубль цены товара
        int dutyWeight = weight * 100; //пошлина за вес равна 100 рублей за каждый килограмм товара
        return (int)dutyPrice + dutyWeight;
    }
}
