class Rectangle {
    int l, b;
    Rectangle(int l, int b) {
        this.l = l;
        this.b = b;
    }

    Rectangle(Rectangle r) {
        this.l = r.l;
        this.b = r.b;
    }

    int getArea() {
        return l * b;
    }

}
public class Seven {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(10, 20);

        Rectangle r2 = new Rectangle(r1);

        System.out.println("Area of r1: " + r1.getArea());
        System.out.println("Area of r2: " + r2.getArea());
    }
}
