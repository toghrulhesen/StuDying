package oop.AbstractTask;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Shape rec= new Rectange(5,6);
        Shape rec1= new Rectange(6,8);
        Shape ciri= new Circle(6);
        Shape ciri1= new Circle(10);

        Shape[]shapes = {rec, rec1 ,ciri,ciri1};


        for (Shape shape : shapes) {
            System.out.println(shape.showInfo());
        }


    }
}
