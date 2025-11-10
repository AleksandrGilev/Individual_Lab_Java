import java.io.*;
import java.util.*;

public class CountryDataProcessor {
    private List<Country> countries;

    public CountryDataProcessor() {
        this.countries = new ArrayList<>();
    }

    // ПУТЬ К ФАЙЛУ УКАЗЫВАЕТСЯ ЗДЕСЬ
    public void loadDataFromFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String name = parts[0].trim();
                    double healthExpenditure = Double.parseDouble(parts[1].trim());
                    double income = Double.parseDouble(parts[2].trim());
                    double inflation = Double.parseDouble(parts[3].trim());
                    double lifeExpectancy = Double.parseDouble(parts[4].trim());

                    countries.add(new Country(name, healthExpenditure, income, inflation, lifeExpectancy));
                }
            }
            System.out.println("Данные успешно загружены из файла: " + filePath);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка формата данных: " + e.getMessage());
        }
    }

    public void displaySortedData(int sortBy) {
        List<Country> sortedList = new ArrayList<>(countries);

        switch (sortBy) {
            case 1:
                sortedList.sort(Comparator.comparing(Country::getName));
                System.out.println("\n=== Сортировка по названию страны ===");
                break;
            case 2:
                sortedList.sort(Comparator.comparing(Country::getHealthExpenditure).reversed());
                System.out.println("\n=== Сортировка по расходам на здравоохранение (по убыванию) ===");
                break;
            case 3:
                sortedList.sort(Comparator.comparing(Country::getIncome).reversed());
                System.out.println("\n=== Сортировка по доходам (по убыванию) ===");
                break;
            case 4:
                sortedList.sort(Comparator.comparing(Country::getInflation));
                System.out.println("\n=== Сортировка по инфляции (по возрастанию) ===");
                break;
            case 5:
                sortedList.sort(Comparator.comparing(Country::getLifeExpectancy).reversed());
                System.out.println("\n=== Сортировка по продолжительности жизни (по убыванию) ===");
                break;
            default:
                System.out.println("\n=== Сортировка по названию страны ===");
                sortedList.sort(Comparator.comparing(Country::getName));
        }

        for (Country country : sortedList) {
            System.out.println(country);
        }
    }

    public void createMatrices() {
        createTwoColumnMatrix();
        createThreeColumnMatrix();
    }

    private void createTwoColumnMatrix() {
        try (PrintWriter writer = new PrintWriter("countries_life_expectancy.txt")) {
            List<Country> sortedByLife = new ArrayList<>(countries);
            sortedByLife.sort(Comparator.comparing(Country::getLifeExpectancy).reversed());

            writer.println("=== Матрица стран по убыванию продолжительности жизни ===");
            writer.println("Страна                | Прод. жизни");
            writer.println("------------------------------------");

            for (Country country : sortedByLife) {
                writer.printf("%-20s | %.2f%n", country.getName(), country.getLifeExpectancy());
            }

            System.out.println("Файл 'countries_life_expectancy.txt' создан успешно");
        } catch (IOException e) {
            System.out.println("Ошибка создания файла: " + e.getMessage());
        }
    }

    private void createThreeColumnMatrix() {
        try (PrintWriter writer = new PrintWriter("countries_comparison.txt")) {
            // Создаем отсортированные списки
            List<Country> byIncome = new ArrayList<>(countries);
            List<Country> byInflation = new ArrayList<>(countries);
            List<Country> byLifeExpectancy = new ArrayList<>(countries);

            byIncome.sort(Comparator.comparing(Country::getIncome));
            byInflation.sort(Comparator.comparing(Country::getInflation));
            byLifeExpectancy.sort(Comparator.comparing(Country::getLifeExpectancy));

            writer.println("=== Сравнительная матрица стран ===");
            writer.printf("%-20s | %-20s | %-20s%n",
                    "По доходам (возр.)", "По инфляции (возр.)", "По прод. жизни (возр.)");
            writer.println("--------------------------------------------------------------------------------");

            int maxSize = Math.max(Math.max(byIncome.size(), byInflation.size()), byLifeExpectancy.size());

            for (int i = 0; i < maxSize; i++) {
                String incomeCol = i < byIncome.size() ? byIncome.get(i).getName() : "";
                String inflationCol = i < byInflation.size() ? byInflation.get(i).getName() : "";
                String lifeCol = i < byLifeExpectancy.size() ? byLifeExpectancy.get(i).getName() : "";

                writer.printf("%-20s | %-20s | %-20s%n", incomeCol, inflationCol, lifeCol);
            }

            System.out.println("Файл 'countries_comparison.txt' создан успешно");
        } catch (IOException e) {
            System.out.println("Ошибка создания файла: " + e.getMessage());
        }
    }

    public List<Country> getCountries() {
        return countries;
    }
}