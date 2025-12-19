package models;

import java.util.ArrayList;

public class Shape {

    private ArrayList<Point> points;

    public Shape() {
        points = new ArrayList<>();
    }

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        double perimeter = 0;

        for (int i = 0; i < points.size() - 1; i++) {
            perimeter += points.get(i).distance(points.get(i + 1));
        }

        if (points.size() > 1) {
            perimeter += points.get(points.size() - 1).distance(points.get(0));
        }

        return perimeter;
    }

    public double getAverageSide() {
        if (points.size() < 2) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double longest = 0;

        for (int i = 0; i < points.size() - 1; i++) {
            double length = points.get(i).distance(points.get(i + 1));
            if (length > longest) {
                longest = length;
            }
        }

        if (points.size() > 1) {
            double last = points.get(points.size() - 1).distance(points.get(0));
            if (last > longest) {
                longest = last;
            }
        }

        return longest;
    }

}

