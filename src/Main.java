public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();

        double weight = 67; // вес в килограммах
        double height = 1.65; // рост в метрах

        int bmi = service.calculate(weight, height);

        System.out.println("Индекс массы тела (BMI): " + bmi); // Ожидаемый результат: 28
    }
}