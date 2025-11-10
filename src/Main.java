import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // ПУТЬ К ФАЙЛУ МОЖНО УКАЗАТЬ И ЗДЕСЬ
        // String filePath = "data_country.csv";

        // Если нужно указать другой путь, можно раскомментировать следующую строку:
        String filePath = "C:/Users/gilev/OneDrive/Desktop/Hogvards/Java/IndLab1/data/data_country.csv";

        CountryDataProcessor processor = new CountryDataProcessor();
        processor.loadDataFromFile(filePath);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Вывести страны с сортировкой");
            System.out.println("2. Создать матрицы в файлах");
            System.out.println("3. Выйти");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    showSortingMenu(processor, scanner);
                    break;
                case 2:
                    processor.createMatrices();
                    break;
                case 3:
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private static void showSortingMenu(CountryDataProcessor processor, Scanner scanner) {
        System.out.println("\n=== ВЫБОР СОРТИРОВКИ ===");
        System.out.println("1. По названию страны");
        System.out.println("2. По расходам на здравоохранение");
        System.out.println("3. По доходам");
        System.out.println("4. По инфляции");
        System.out.println("5. По продолжительности жизни");
        System.out.print("Выберите параметр для сортировки: ");

        int sortBy = scanner.nextInt();
        processor.displaySortedData(sortBy);
    }
}