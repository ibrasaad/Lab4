public class Circle extends Shape  {
private double radius;

    public Circle (double radius){
        this.radius = radius;

    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double calculateArea(){
        return 3.14 * (radius*radius);
    }
    public double calculateCircumference(){
     return 2*3.14*radius;
    }


    @Override
    public String toString() {
        return "Circle " +
                "radius = " + radius +" Area = " +String.format("%.2f",calculateArea())+" Circumference = "+String.format("%.2f",calculateCircumference());
    }

}
