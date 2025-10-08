//Part a: Sorting Employee Objects Using Lambda Expressions

import java.util.*;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary + ")";
    }
}

public class EmployeeSortDemo {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee("Alice", 30, 70000),
            new Employee("Bob", 25, 85000),
            new Employee("Charlie", 28, 60000),
            new Employee("David", 35, 90000)
        ));

        // Sort by name (alphabetically)
        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("Sorted by name:");
        employees.forEach(System.out::println);

        // Sort by age (ascending)
        employees.sort(Comparator.comparingInt(e -> e.age));
        System.out.println("\nSorted by age:");
        employees.forEach(System.out::println);

        // Sort by salary (descending)
        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("\nSorted by salary (descending):");
        employees.forEach(System.out::println);
    }
}


//Part b: Filtering and Sorting Students Using Streams

import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

public class StudentFilterSortDemo {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("John", 80),
            new Student("Emma", 72),
            new Student("Sophia", 90),
            new Student("Mike", 65),
            new Student("Olivia", 78)
        );

        System.out.println("Students with marks > 75, sorted by marks:");
        students.stream()
            .filter(s -> s.marks > 75)
            .sorted(Comparator.comparingDouble(s -> s.marks))
            .map(s -> s.name)
            .forEach(System.out::println);
    }
}


//Part c: Stream Operations on Product Dataset

import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.Optional;

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}

public class ProductStreamDemo {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 1200, "Electronics"),
            new Product("Smartphone", 800, "Electronics"),
            new Product("Tablet", 450, "Electronics"),
            new Product("Refrigerator", 1500, "Appliances"),
            new Product("Microwave", 200, "Appliances"),
            new Product("Blender", 150, "Appliances"),
            new Product("T-Shirt", 25, "Clothing"),
            new Product("Jeans", 60, "Clothing"),
            new Product("Jacket", 120, "Clothing")
        );

        // Group by category
        Map<String, List<Product>> groupedByCategory = products.stream()
            .collect(Collectors.groupingBy(p -> p.category));
        System.out.println("Products grouped by category:");
        groupedByCategory.forEach((cat, prodList) -> {
            System.out.println(cat + ": " + prodList);
        });

        // Find the most expensive product in each category
        Map<String, Optional<Product>> mostExpensiveByCategory = products.stream()
            .collect(Collectors.groupingBy(
                p -> p.category,
                Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
            ));
        System.out.println("\nMost expensive product by category:");
        mostExpensiveByCategory.forEach((cat, prod) -> {
            System.out.println(cat + ": " + prod.orElse(null));
        });

        // Calculate average price of all products
        double avgPrice = products.stream()
            .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage price of all products: $" + avgPrice);
    }
}
