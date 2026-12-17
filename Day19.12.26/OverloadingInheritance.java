
class Shape {
    void render() {
        System.out.println("Drawing a Shape");
    }
}

class Circle extends Shape {
    @Override
    void render() {
        System.out.println("Drawing a Circle");
    }
}

class Square extends Shape {
    @Override
    void render() {
        System.out.println("Drawing a Square");
    }
}

class Renderer {

    // Overloaded methods
    void draw(Shape s) {
        System.out.println("Overloaded draw(Shape)");
    }

    void draw(Circle c) {
        System.out.println("Overloaded draw(Circle)");
    }

    void draw(Square s) {
        System.out.println("Overloaded draw(Square)");
    }

    // Fixed design: runtime overriding
    void drawFixed(Shape s) {
        s.render();
    }
}

public class OverloadingInheritance {
    public static void main(String[] args) {

        Renderer r = new Renderer();

        Shape s1 = new Circle();
        Shape s2 = new Square();

        System.out.println("BROKEN VERSION - OVERLOADING");

        // Compile-time type is Shape.
        r.draw(s1);
        r.draw(s2);

        System.out.println("\nFIXED VERSION - OVERRIDING");

        // Runtime object decides which render() method runs.
        r.drawFixed(s1);
        r.drawFixed(s2);
    }
}
