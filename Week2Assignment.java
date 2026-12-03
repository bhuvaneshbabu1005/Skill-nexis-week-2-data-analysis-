/*
 * Week 2 - Object-Oriented Programming (OOP Concepts in Java)
 * ------------------------------------------------------------
 * Single-file submission covering:
 *   Assignment 1  : Student Class Implementation        (also Practice Q1)
 *   Assignment 2  : Vehicle Inheritance Example         (also Practice Q3)
 *   Practice Q2   : BankAccount with deposit()/withdraw()
 *   Practice Q4   : Interface Shape with area()/perimeter()
 *   Practice Q5   : Method overloading and overriding
 *   Mini Project  : Library Management System (OOP)
 *
 * Compile : javac Week2Assignment.java
 * Run     : java Week2Assignment
 */

import java.util.ArrayList;
import java.util.List;

/* =====================================================================
 * ASSIGNMENT 1 / PRACTICE Q1 : Student class
 * Concepts: class & object, constructor overloading, encapsulation
 * ===================================================================== */
class Student {
    private String name;
    private int rollNumber;
    private double marks;

    public Student() {
        this("Unknown", 0, 0.0);
    }

    public Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getRollNumber() { return rollNumber; }
    public void setRollNumber(int rollNumber) { this.rollNumber = rollNumber; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) this.marks = marks;
        else System.out.println("Invalid marks! Must be between 0 and 100.");
    }

    public String getGrade() {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }

    public void displayInfo() {
        System.out.println("Name        : " + name);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Marks       : " + marks);
        System.out.println("Grade       : " + getGrade());
        System.out.println("---------------------------");
    }
}

/* =====================================================================
 * ASSIGNMENT 2 / PRACTICE Q3 : Vehicle -> Car, Bike
 * Concepts: inheritance, super, method overriding, polymorphism
 * ===================================================================== */
class Vehicle {
    protected String brand;
    protected int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void start() {
        System.out.println(brand + " vehicle is starting.");
    }

    public void move() {
        System.out.println(brand + " is moving at " + speed + " km/h.");
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Top speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    private int doors;

    public Car(String brand, int speed, int doors) {
        super(brand, speed);
        this.doors = doors;
    }

    @Override
    public void start() {
        System.out.println(brand + " car starts with a key/push-button ignition.");
    }

    @Override
    public void move() {
        System.out.println(brand + " car drives on 4 wheels at " + speed + " km/h.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors);
    }
}

class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    @Override
    public void start() {
        System.out.println(brand + " bike starts with a kick/self-start.");
    }

    @Override
    public void move() {
        System.out.println(brand + " bike rides on 2 wheels at " + speed + " km/h.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Geared: " + (hasGear ? "Yes" : "No"));
    }
}

/* =====================================================================
 * PRACTICE Q2 : BankAccount with deposit() and withdraw()
 * ===================================================================== */
class BankAccount {
    private String accountHolder;
    private long accountNumber;
    private double balance;

    public BankAccount(String accountHolder, long accountNumber, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Current balance: " + balance);
        } else {
            balance -= amount;
            System.out.println("Withdrew " + amount + ". New balance: " + balance);
        }
    }

    public double getBalance() { return balance; }

    public void displayInfo() {
        System.out.println("Holder: " + accountHolder + ", Account No: " + accountNumber
                + ", Balance: " + balance);
    }
}

/* =====================================================================
 * PRACTICE Q4 : Interface Shape with area() and perimeter()
 * ===================================================================== */
interface Shape {
    double area();
    double perimeter();
}

class Circle implements Shape {
    private double radius;

    public Circle(double radius) { this.radius = radius; }

    public double area() { return Math.PI * radius * radius; }
    public double perimeter() { return 2 * Math.PI * radius; }
}

class Rectangle implements Shape {
    private double length, width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() { return length * width; }
    public double perimeter() { return 2 * (length + width); }
}

/* =====================================================================
 * PRACTICE Q5 : Method overloading and overriding
 * ===================================================================== */
class Calculator {
    // Overloading: same name, different parameters (resolved at compile time)
    public int add(int a, int b) { return a + b; }
    public int add(int a, int b, int c) { return a + b + c; }
    public double add(double a, double b) { return a + b; }
}

class Animal {
    public void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class Dog extends Animal {
    // Overriding: same signature as the parent method (resolved at run time)
    @Override
    public void sound() {
        System.out.println("Dog barks.");
    }
}

class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat meows.");
    }
}

/* =====================================================================
 * MINI PROJECT : Library Management System
 * Classes: Book, Library, User (extends abstract Person)
 * Concepts: inheritance, abstraction, encapsulation
 * ===================================================================== */
class Book {
    private int id;
    private String title;
    private String author;
    private boolean available = true;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " by " + author
                + (available ? " (Available)" : " (Borrowed)");
    }
}

// Abstraction
abstract class Person {
    protected String name;

    public Person(String name) { this.name = name; }

    public String getName() { return name; }

    public abstract String getRole();
}

// Inheritance
class User extends Person {
    private int userId;
    private List<Book> borrowedBooks = new ArrayList<>();

    public User(int userId, String name) {
        super(name);
        this.userId = userId;
    }

    public int getUserId() { return userId; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    @Override
    public String getRole() { return "Library Member"; }

    public void showBorrowedBooks() {
        System.out.println(name + " has borrowed:");
        if (borrowedBooks.isEmpty()) {
            System.out.println("  (none)");
        } else {
            for (Book b : borrowedBooks) System.out.println("  " + b.getTitle());
        }
    }
}

class Library {
    private List<Book> books = new ArrayList<>();
    private static final int MAX_BOOKS_PER_USER = 3;

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book.getTitle());
    }

    private Book findBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) return b;
        }
        return null;
    }

    public void borrowBook(User user, int bookId) {
        Book book = findBook(bookId);
        if (book == null) {
            System.out.println("Book not found.");
        } else if (!book.isAvailable()) {
            System.out.println("Sorry, \"" + book.getTitle() + "\" is already borrowed.");
        } else if (user.getBorrowedBooks().size() >= MAX_BOOKS_PER_USER) {
            System.out.println(user.getName() + " has reached the borrowing limit.");
        } else {
            book.setAvailable(false);
            user.getBorrowedBooks().add(book);
            System.out.println(user.getName() + " borrowed \"" + book.getTitle() + "\".");
        }
    }

    public void returnBook(User user, int bookId) {
        Book book = findBook(bookId);
        if (book != null && user.getBorrowedBooks().remove(book)) {
            book.setAvailable(true);
            System.out.println(user.getName() + " returned \"" + book.getTitle() + "\".");
        } else {
            System.out.println("This book was not borrowed by " + user.getName() + ".");
        }
    }

    public void displayBooks() {
        System.out.println("--- Library Catalogue ---");
        for (Book b : books) System.out.println(b);
        System.out.println("-------------------------");
    }
}

/* =====================================================================
 * MAIN : runs every part of the Week 2 assignment in order
 * ===================================================================== */
public class Week2Assignment {

    private static void heading(String title) {
        System.out.println();
        System.out.println("=====================================================");
        System.out.println(title);
        System.out.println("=====================================================");
    }

    private static void assignment1() {
        heading("Assignment 1 / Practice Q1: Student Class");
        Student s1 = new Student("Arun", 101, 87.5);
        Student s2 = new Student("Priya", 102, 92.0);
        Student s3 = new Student();

        s3.setName("Karthik");
        s3.setRollNumber(103);
        s3.setMarks(65);

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
    }

    private static void assignment2() {
        heading("Assignment 2 / Practice Q3: Vehicle Inheritance");
        Vehicle[] vehicles = {
            new Vehicle("Generic", 60),
            new Car("Toyota", 180, 4),
            new Bike("Yamaha", 130, true)
        };

        for (Vehicle v : vehicles) {
            v.displayInfo();
            v.start();
            v.move();
            System.out.println("---------------------------");
        }
    }

    private static void practice2() {
        heading("Practice Q2: BankAccount");
        BankAccount acc = new BankAccount("Arun", 1234567890L, 5000);
        acc.displayInfo();
        acc.deposit(2000);
        acc.withdraw(1500);
        acc.withdraw(10000);
        acc.displayInfo();
    }

    private static void practice4() {
        heading("Practice Q4: Shape Interface");
        Shape[] shapes = { new Circle(5), new Rectangle(4, 6) };

        for (Shape s : shapes) {
            System.out.printf("%s -> Area: %.2f, Perimeter: %.2f%n",
                    s.getClass().getSimpleName(), s.area(), s.perimeter());
        }
    }

    private static void practice5() {
        heading("Practice Q5: Overloading and Overriding");
        Calculator calc = new Calculator();
        System.out.println("add(2, 3)        = " + calc.add(2, 3));
        System.out.println("add(2, 3, 4)     = " + calc.add(2, 3, 4));
        System.out.println("add(2.5, 3.5)    = " + calc.add(2.5, 3.5));

        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.sound();
        a2.sound();
    }

    private static void miniProject() {
        heading("Mini Project: Library Management System");
        Library library = new Library();
        library.addBook(new Book(1, "Clean Code", "Robert C. Martin"));
        library.addBook(new Book(2, "Effective Java", "Joshua Bloch"));
        library.addBook(new Book(3, "Head First Java", "Kathy Sierra"));

        User u1 = new User(101, "Arun");
        User u2 = new User(102, "Priya");

        library.displayBooks();

        library.borrowBook(u1, 1);
        library.borrowBook(u2, 1);   // already borrowed
        library.borrowBook(u2, 2);

        library.displayBooks();
        u1.showBorrowedBooks();

        library.returnBook(u1, 1);
        library.borrowBook(u2, 1);   // now available

        library.displayBooks();
        System.out.println(u1.getName() + " is a " + u1.getRole());
    }

    public static void main(String[] args) {
        assignment1();
        assignment2();
        practice2();
        practice4();
        practice5();
        miniProject();
    }
}
