package oop.AbstractTask;

public class Rectange extends Shape {

    public int height;
    public int width;

    public Rectange(int height, int width) {
        this.height = height;
        this.width = width;
    }

    @Override
    int calcualteArea() {
        return height * width;
    }

    @Override
    int calculatePerimeter() {
        return 2 * (height + width);
    }

    @Override
    String showInfo() {
        return "\n\nShape:" +
                "\n\tRectangle:" +
                "\n\t\tHeight= " + height +
                "\n\t\tWidth= " + width +
                "\n\tInfo:" +
                "\n\t\tArea= " + calcualteArea() +
                "\n\t\tPerimeter= " + calculatePerimeter();
    }
}
