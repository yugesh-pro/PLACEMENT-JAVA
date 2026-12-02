class Shape {

    void draw() {
        System.out.println("Shape.draw");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Circle.draw");
    }
}

class Square extends Shape {

    @Override
    void draw() {
        System.out.println("Square.draw");
    }
}

class Renderer {

    void draw(Shape s) {
        System.out.println("Overload: Shape");
    }

    void draw(Circle c) {
        System.out.println("Overload: Circle");
    }

    void draw(Square s) {
        System.out.println("Overload: Square");
    }
}

class OverloadingDemo {

    public static void main(String[] args) {

        Renderer r = new Renderer();

        Shape s = new Circle();

        System.out.println("Overloading:");
        r.draw(s);

        System.out.println("Overriding:");
        s.draw();

        Shape sq = new Square();
        sq.draw();
    }
}