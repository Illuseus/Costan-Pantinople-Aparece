import java.util.*;

enum OrderStatus { PLACED, PREPARING, DELIVERED }
enum DriverStatus { AVAILABLE, BUSY }

class Order {
    int id;
    String customer;
    String merchant;
    String driver;
    List<String> items;
    OrderStatus status;

    Order(int id, String customer, String merchant, List<String> items) {
        this.id = id;
        this.customer = customer;
        this.merchant = merchant;
        this.items = items;
        this.status = OrderStatus.PLACED;
    }

    public String toString() {
        return "Order " + id + " | " + customer + " -> " + merchant +
               " | " + items + " | " + status;
    }
}

class Driver {
    String name;
    DriverStatus status = DriverStatus.AVAILABLE;

    Driver(String name) { this.name = name; }

    void deliver(Order o) {
        status = DriverStatus.BUSY;
        o.driver = name;
        o.status = OrderStatus.DELIVERED;
        System.out.println(name + " delivered " + o);
        status = DriverStatus.AVAILABLE;
    }
}

class Merchant {
    String name;
    Merchant(String name) { this.name = name; }

    void prepare(Order o) {
        o.status = OrderStatus.PREPARING;
        System.out.println(name + " preparing " + o);
    }
}

class Customer {
    String name;
    Customer(String name) { this.name = name; }

    Order order(DeliverySystem sys, String merchant, List<String> items) {
        return sys.newOrder(this.name, merchant, items);
    }
}

class DeliverySystem {
    List<Order> orders = new ArrayList<>();
    List<Driver> drivers = new ArrayList<>();
    List<Merchant> merchants = new ArrayList<>();
    int nextId = 1;

    Order newOrder(String customer, String merchant, List<String> items) {
        Order o = new Order(nextId++, customer, merchant, items);
        orders.add(o);
        System.out.println("New order created: " + o);
        return o;
    }

    void assignDriver(Order o) {
        for (Driver d : drivers) {
            if (d.status == DriverStatus.AVAILABLE) {
                d.deliver(o);
                return;
            }
        }
        System.out.println("No available driver for order " + o.id);
    }
}

public class SimpleHearthWay {
    public static void main(String[] args) {
        DeliverySystem sys = new DeliverySystem();

        Merchant m = new Merchant("Green Bistro");
        Driver d = new Driver("Bob");
        sys.merchants.add(m);
        sys.drivers.add(d);

        Customer c = new Customer("Alice");
        Order o = c.order(sys, m.name, Arrays.asList("Salad", "Juice"));

        m.prepare(o);
        sys.assignDriver(o);

        System.out.println("System finished successfully.");
    }
}
