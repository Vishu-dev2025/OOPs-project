import java.util.*;

class Car {
    String model;
    String number;
    boolean isAvailable;
    int pricePerDay;

    Car(String model, String number, int pricePerDay) {
        this.model = model;
        this.number = number;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }
}

class Customer {
    String name;
    String carRented;
    int daysRented;
    int bill;

    Customer(String name) {
        this.name = name;
        this.carRented = null;
        this.daysRented = 0;
        this.bill = 0;
    }
}

class RentalService {
    List<Car> cars = new ArrayList<>();

    void addCar(Car car) {
        cars.add(car);
        System.out.println("Car added: " + car.model + " - " + car.number);
    }

    void showAvailableCars() {
        System.out.println("Available Cars:");
        boolean found = false;
        for (Car car : cars) {
            if (car.isAvailable) {
                System.out.println(car.model + " - " + car.number + " | ₹" + car.pricePerDay + " per day");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No cars available.");
        }
    }

    void rentCar(String model, int days, Customer customer) {
        for (Car car : cars) {
            if (car.model.equalsIgnoreCase(model) && car.isAvailable) {
                car.isAvailable = false;
                customer.carRented = car.number;
                customer.daysRented = days;
                customer.bill = days * car.pricePerDay;
                System.out.println(customer.name + " rented " + car.model + " for " + days + " days.");
                System.out.println("Estimated Bill: ₹" + customer.bill);
                return;
            }
        }
        System.out.println("Car not available.");
    }

    void returnCar(Customer customer) {
        if (customer.carRented == null) {
            System.out.println("You have not rented any car.");
            return;
        }
        for (Car car : cars) {
            if (car.number.equals(customer.carRented)) {
                car.isAvailable = true;
                System.out.println(customer.name + " returned " + car.model);
                System.out.println("Total Bill to Pay: ₹" + customer.bill);
                customer.carRented = null;
                customer.daysRented = 0;
                customer.bill = 0;
                return;
            }
        }
    }
}

public class carrentalsystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RentalService service = new RentalService();

        // Add cars with price per day
        service.addCar(new Car("Honda City", "MH12AB1234", 800));
        service.addCar(new Car("Hyundai i20", "MH12CD5678", 600));
        service.addCar(new Car("Maruti Swift", "MH14EF9101", 500));

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        Customer customer = new Customer(name);

        while (true) {
            System.out.println("\n--- Car Rental Menu ---");
            System.out.println("1. Show Available Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return Car");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    service.showAvailableCars();
                    break;
                case 2:
                    System.out.print("Enter car model to rent: ");
                    String model = sc.nextLine();
                    System.out.print("Enter number of days: ");
                    int days = sc.nextInt();
                    sc.nextLine(); // consume newline
                    service.rentCar(model, days, customer);
                    break;
                case 3:
                    service.returnCar(customer);
                    break;
                case 4:
                    System.out.println("Thank you! Visit again.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
