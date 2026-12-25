package oop.InterfaceTask;

public class Circle implements Shape {
    public int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    @Override
    public int calcualteArea() {
        return 3 * radius * radius;
    }

    @Override
    public int calculatePerimeter() {
        return 2 * 3 * radius;
    }

    @Override
    public String showInfo() {
        return "\n\nShape:" +
                "\n\tCircle:" +
                "\n\t\tRadius= " + radius +
                "\n\tInfo:" +
                "\n\t\tArea=" + calcualteArea() +
                "\n\t\tPerimeter=" + calculatePerimeter();
    }


}
