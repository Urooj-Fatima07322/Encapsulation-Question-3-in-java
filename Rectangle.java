public class Rectangle {
    private double width;
    private double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    public void setWidth(double width) {
        if (width > 0) {
             this.width = width;
        } else {
            System.out.println("Width must be positive.");
        }
    }

    public void setHeight(double height) {
        if (height > 0) {
             this.height = height;
        } else {
            System.out.println("Height must be positive.");
        }
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}

class RectangleTest {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5, 3);
        System.out.println("Area: " + rect.getArea());
        System.out.println("Perimeter: " + rect.getPerimeter());

        rect.setWidth(7);
        rect.setHeight(4);
        System.out.println("Updated Area: " + rect.getArea());
        System.out.println("Updated Perimeter: " + rect.getPerimeter());
    }
}