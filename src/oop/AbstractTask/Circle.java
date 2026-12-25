package oop.AbstractTask;

public class Circle extends Shape {
    public int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    @Override
    int calcualteArea() {
        return 3 * radius * radius;
    }

    @Override
    int calculatePerimeter() {
        return 2 * 3 * radius;
    }

    @Override
    String showInfo() {
        return "\n\nShape:" +
                "\n\tCircle:" +
                "\n\t\tRadius= " + radius +
                "\n\tInfo:" +
                "\n\t\tArea=" + calcualteArea() +
                "\n\t\tPerimeter=" + calculatePerimeter();
    }


}
