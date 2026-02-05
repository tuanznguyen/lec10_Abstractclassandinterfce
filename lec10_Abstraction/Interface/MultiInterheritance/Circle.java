package lec10_Abstraction.Interface.MultiInterheritance;

public class Circle implements lShape, lColor {

    @Override
    public void drawShape() {
        System.out.println("Drawing a circle");
    }

    @Override
    public void fillColor() {
        System.out.println("Filling the circle with green");
    }
}
