package oop.InterfaceTask;

public class Rectange implements Shape {

    public int height;
    public int width;

    public Rectange(int height, int width) {
        this.height = height;
        this.width = width;
    }

    @Override
    public int calcualteArea() {
        return height * width;
    }

    @Override
    public int calculatePerimeter() {
        return 2 * (height + width);
    }

    @Override
    public String showInfo() {
        return "\n\nShape:" +
                "\n\tRectangle:" +
                "\n\t\tHeight= " + height +
                "\n\t\tWidth= " + width +
                "\n\tInfo:" +
                "\n\t\tArea= " + calcualteArea() +
                "\n\t\tPerimeter= " + calculatePerimeter();
    }
}
