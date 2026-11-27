package org.example;

import point.Point;
import point.Line;

public class Main {
    public static void main(String[] args) {

        Point p1 = new Point(2, 3);
        Point p2 = new Point(6, 6);

        Line line = new Line(p1, p2);

        System.out.println("Line: " + line);
        System.out.println("Line Length: " + line.length());

        Line line2 = new Line();

        System.out.println("Default Line: " + line2);

        line2.setP1(p1);
        line2.setP2(p2);

        System.out.println("Updated Line: " + line2);
        System.out.println("Updated Length: " + line2.length());

        System.out.println("First Point: " + line.getP1());
        System.out.println("Second Point: " + line.getP2());
    }
}