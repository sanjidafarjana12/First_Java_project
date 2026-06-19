package basic_c0de;
//Online Food Ordering System

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;


// INTERFACE
interface Billable {
    double calculateTotal(int qty);
}

// GENERIC CLASS
class Box<T> {
    private T item;
    public void set(T item) {
        this.item = item;
    }
    public T get() {
        return item;
    }
}

// ABSTRACT CLASS
abstract class Food implements Billable {

    private String name;
    private double price;

    public Food(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    protected double getPrice() {
        return price;
    }

    abstract public String category();
}


// INHERITANCE
class Pizza extends Food {

    public Pizza() {
        super("Pizza", 350);
    }

    public double calculateTotal(int qty) {
        return getPrice() * qty;
    }

    public String category() {
        return "Fast Food";
    }
}

class Burger extends Food {

    public Burger() {
        super("Burger", 150);
    }

    public double calculateTotal(int qty) {
        return getPrice() * qty;
    }

    public String category() {
        return "Fast Food";
    }
}

class Coffee extends Food {

    public Coffee() {
        super("Coffee", 120);
    }

    public double calculateTotal(int qty) {
        return getPrice() * qty;
    }

    public String category() {
        return "Beverage";
    }
}

class Fries extends Food {

    public Fries() {
        super("Fries", 100);
    }

    public double calculateTotal(int qty) {
        return getPrice() * qty;
    }

    public String category() {
        return "Snacks";
    }
}

// CUSTOM EXCEPTION
class QuantityException extends Exception {
    public QuantityException(String msg) {
        super(msg);
    }
}


// MULTITHREADING
class OrderThread extends Thread {

    private Food food;
    private int qty;
    private String promoCode;

    public OrderThread(Food food, int qty, String promoCode) {
        this.food = food;
        this.qty = qty;
        this.promoCode = promoCode;
    }

    public void run() {
        try {
            validate();

            double bill = food.calculateTotal(qty);

            if (promoCode.equals("SAVE20")) {
                bill = bill * 0.80;
                System.out.println("Promo Code Applied!");
            } 
            else if (!promoCode.equals("NONE")) {
                System.out.println("Invalid Promo Code");
            }

            display(bill);
            OrderHistory.add(food.getName() + " x " + qty + "\nTotal Bill: " + bill);

        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void validate() throws QuantityException {
        if (qty <= 0) {
            throw new QuantityException("Quantity must be positive");
        }
    }

    private void display(double bill) {
        System.out.println("\nItem     : " + food.getName());
        System.out.println("Category : " + food.category());
        System.out.println("Quantity : " + qty);
        System.out.println("Bill     : " + bill);
    }
}


// UTILITY CLASS
class Menu {
	
    public static void show() {
        System.out.println("1. Pizza");
        System.out.println("2. Burger");
        System.out.println("3. Coffee");
        System.out.println("4. Fries");
    }

    public static Food select(int choice) {
        switch (choice) {
            case 1: return new Pizza();
            case 2: return new Burger();
            case 3: return new Coffee();
            case 4: return new Fries();
            default: return new Pizza();
        }
    }
}


// FINAL CLASS
final class OrderHistory {

    private static List<String> history = new ArrayList<>();

    public static void add(String record) {
        history.add(record);
    }

    public static void show() {
        for (String s : history) {
            System.out.println(s);
        }
    }
}



//MAIN CLASS
public class project1 {

	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {

	        System.out.println("ONLINE FOOD ORDERING SYSTEM");
	        System.out.println("----------------------------");
	        Menu.show();

	        System.out.print("\nChoose food: ");
	        int choice = sc.nextInt();

	        Food food = Menu.select(choice);

	        System.out.print("Enter quantity: ");
	        int qty = sc.nextInt();

	        System.out.print("\nDo you have promo code? (yes/no): ");
	        String promoChoice = sc.next();

	        String promoCode = "NONE";
	        
	        if (promoChoice.equalsIgnoreCase("yes")) {
	            System.out.print("Enter Promo Code: ");
	            promoCode = sc.next();
	        }

	        Box<Food> box = new Box<>();
	        box.set(food);

	        OrderThread t = new OrderThread(box.get(), qty, promoCode);
	        t.start();

	        try {
	            t.join();
	        } 
	        catch (InterruptedException e) {
	            System.out.println("Thread interrupted");
	        }

	        System.out.println("\nOrder History: ");
	        OrderHistory.show();

	        sc.close();
	    }
}
