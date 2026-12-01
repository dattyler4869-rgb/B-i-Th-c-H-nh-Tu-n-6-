
import java.util.ArrayList;

// Lop cha Shape
abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    public abstract double getArea();
}

// Lop Rectangle ke thua Shape
class Rectangle extends Shape {
    private int length;
    private int width;

    public Rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }
}

// Lop Triangle ke thua Shape
class Triangle extends Shape {
    private int base;
    private int height;

    public Triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return (double) base * height / 2;
    }
}

// Lop quan ly danh sach hinh
class ShapeManager {
    private ArrayList<Shape> shapes = new ArrayList<>();

    // Them hinh vao danh sach
    public void addShape(Shape s) {
        shapes.add(s);
    }

    // Hien thi thong tin tat ca cac hinh
    public void displayAll() {
        if (shapes.isEmpty()) {
            System.out.println("Danh sach hinh dang rong!");
            return;
        }

        for (Shape s : shapes) {
            System.out.println("Loai hinh: "
                    + s.getClass().getSimpleName());
            System.out.println("Mau sac: " + s.color);
            System.out.println("Dien tich: " + s.getArea());
            System.out.println("------------------------");
        }
    }

    // Tinh tong dien tich cac hinh
    public double calculateTotalArea() {
        double total = 0;

        for (Shape s : shapes) {
            total += s.getArea();
        }

        return total;
    }
}

// Lop Main
public class Main {
    public static void main(String[] args) {

        // Tao doi tuong quan ly
        ShapeManager manager = new ShapeManager();

        // Tao cac doi tuong Rectangle
        Rectangle r1 = new Rectangle("Do", 10, 5);
        Rectangle r2 = new Rectangle("Xanh", 8, 4);

        // Tao cac doi tuong Triangle
        Triangle t1 = new Triangle("La", 6, 4);
        Triangle t2 = new Triangle("Vang", 10, 5);

        // Them cac hinh vao danh sach
        manager.addShape(r1);
        manager.addShape(r2);
        manager.addShape(t1);
        manager.addShape(t2);

        // Hien thi danh sach hinh
        System.out.println("===== DANH SACH CAC HINH =====");
        manager.displayAll();

        // Tinh tong dien tich
        System.out.println("===== TONG DIEN TICH =====");
        System.out.println("Tong dien tich cac hinh: "
                + manager.calculateTotalArea());
    }
}
