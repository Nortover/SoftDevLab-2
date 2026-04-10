import java.time.Year;
import java.util.Scanner;

class Bus {
    private String driverName;
    private String busNumber;
    private int routeNumber;
    private String brand;
    private int startYear;
    private int mileage;

    public Bus(String driverName, String busNumber, int routeNumber, String brand, int startYear, int mileage) {
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeNumber = routeNumber;
        this.brand = brand;
        this.startYear = startYear;
        this.mileage = mileage;
    }

    public int getRouteNumber() { return routeNumber; }
    public int getStartYear() { return startYear; }
    public int getMileage() { return mileage; }

    public void printRow() {
        System.out.printf("| %-18s | %-14s | %-8d | %-10s | %-8d | %-10d |\n",
                driverName, busNumber, routeNumber, brand, startYear, mileage);
    }

    public static void printHeader() {
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.printf("| %-18s | %-14s | %-8s | %-10s | %-8s | %-10s |\n",
                "Водій", "Номер автобуса", "Маршрут", "Марка", "Рік поч.", "Пробіг, км");
        System.out.println("--------------------------------------------------------------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Bus[] buses = new Bus[5];

        buses[0] = new Bus("Іванов І.І.", "АА1234ВВ", 10, "Богдан", 2010, 150000);
        buses[1] = new Bus("Петров П.П.", "АА5678ВВ", 15, "Еталон", 2015, 80000);
        buses[2] = new Bus("Сидоров С.С.", "ВС9012АХ", 10, "Mercedes", 2008, 300000);
        buses[3] = new Bus("Коваленко К.К.", "КЕ3456ІО", 22, "MAN", 2020, 50000);
        buses[4] = new Bus("Мельник М.М.", "ВХ7890СЕ", 15, "Богдан", 2011, 120000);

        printBuses(buses);

        int searchRoute = readIntWithExceptionHandling(scanner, "\nВведіть номер маршруту для пошуку: ");
        searchByRoute(buses, searchRoute);

        int minAge = readIntWithExceptionHandling(scanner, "\nВведіть кількість років експлуатації для пошуку: ");
        searchByAge(buses, minAge);

        int minMileage = readIntWithExceptionHandling(scanner, "\nВведіть мінімальний пробіг (км) для пошуку: ");
        searchByMileage(buses, minMileage);

        scanner.close();
    }

    private static void searchByRoute(Bus[] buses, int routeNumber) {
        boolean found = false;
        for (Bus b : buses) {
            if (b.getRouteNumber() == routeNumber) {
                if (!found) {
                    Bus.printHeader();
                    found = true;
                }
                b.printRow();
            }
        }
        if (!found) {
            System.out.println("Дані за заданим критерієм відсутні.");
        } else {
            System.out.println("--------------------------------------------------------------------------------------");
        }
    }

    private static void searchByAge(Bus[] buses, int minAge) {
        int currentYear = Year.now().getValue();
        boolean found = false;
        for (Bus b : buses) {
            if ((currentYear - b.getStartYear()) > minAge) {
                if (!found) {
                    Bus.printHeader();
                    found = true;
                }
                b.printRow();
            }
        }
        if (!found) {
            System.out.println("Дані за заданим критерієм відсутні.");
        } else {
            System.out.println("--------------------------------------------------------------------------------------");
        }
    }

    private static void searchByMileage(Bus[] buses, int minMileage) {
        boolean found = false;
        for (Bus b : buses) {
            if (b.getMileage() > minMileage) {
                if (!found) {
                    Bus.printHeader();
                    found = true;
                }
                b.printRow();
            }
        }
        if (!found) {
            System.out.println("Дані за заданим критерієм відсутні.");
        } else {
            System.out.println("--------------------------------------------------------------------------------------");
        }
    }

    private static int readIntWithExceptionHandling(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value <= 0) {
                    System.out.println("Помилка: Значення має бути додатнім числом. Спробуйте ще раз.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Помилка типу даних: Введено некоректні символи. Будь ласка, введіть ціле число.");
            }
        }
    }

    private static void printBuses(Bus[] buses) {
        Bus.printHeader();
        for (Bus b : buses) {
            b.printRow();
        }
        System.out.println("--------------------------------------------------------------------------------------");
    }
}