import java.util.List;

/**
 * Object-oriented programming practice: abstraction, inheritance, polymorphism and encapsulation.
 * Compile and run:  javac OopPractice.java && java OopPractice
 */
public class OopPractice {

    /** Abstraction: a shape must be able to report its area and perimeter. */
    interface Shape {
        double area();
        double perimeter();
        String name();
    }

    static class Circle implements Shape {
        private final double radius;
        Circle(double radius) { this.radius = radius; }
        public double area() { return Math.PI * radius * radius; }
        public double perimeter() { return 2 * Math.PI * radius; }
        public String name() { return "Circle"; }
    }

    static class Rectangle implements Shape {
        protected final double width, height;
        Rectangle(double width, double height) { this.width = width; this.height = height; }
        public double area() { return width * height; }
        public double perimeter() { return 2 * (width + height); }
        public String name() { return "Rectangle"; }
    }

    /** Inheritance: a square is a rectangle with equal sides. */
    static class Square extends Rectangle {
        Square(double side) { super(side, side); }
        @Override public String name() { return "Square"; }
    }

    /** Encapsulation: the salary can only be changed through a validated method. */
    static class Employee {
        private final String name;
        private double salary;

        Employee(String name, double salary) {
            this.name = name;
            setSalary(salary);
        }

        void setSalary(double salary) {
            if (salary < 0) throw new IllegalArgumentException("Salary cannot be negative");
            this.salary = salary;
        }

        double getSalary() { return salary; }
        String getName() { return name; }
        double monthlyPay() { return salary / 12; }
        String title() { return "Employee"; }
    }

    static class Manager extends Employee {
        private final double bonus;
        Manager(String name, double salary, double bonus) { super(name, salary); this.bonus = bonus; }
        @Override double monthlyPay() { return super.monthlyPay() + bonus / 12; }
        @Override String title() { return "Manager"; }
    }

    public static void main(String[] args) {
        // Polymorphism: the same call behaves differently for each shape.
        List<Shape> shapes = List.of(new Circle(2), new Rectangle(3, 4), new Square(5));
        for (Shape s : shapes) {
            System.out.printf("%-10s area=%7.2f perimeter=%6.2f%n", s.name(), s.area(), s.perimeter());
        }

        List<Employee> staff = List.of(new Employee("Anika", 60000), new Manager("Imran", 90000, 12000));
        for (Employee e : staff) {
            System.out.printf("%-9s %-6s monthly pay: %.2f%n", e.title(), e.getName(), e.monthlyPay());
        }

        try {
            staff.get(0).setSalary(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("Rejected: " + ex.getMessage());
        }
    }
}
