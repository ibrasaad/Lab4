public class Rectangle extends Shape {
    private double height;
    private double width;


    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }


    public double calculateArea(){
        return width*height;
    }
    public double calculateCircumference(){
        return 2*(width+height);
    }

    @Override
    public String toString() {
        return "Rectangle " +
                " width=" + width +
                ", height=" + height + " Perimeter =  "+String.format("%.2f",calculateCircumference()) +" Area = " + String.format("%.2f",calculateArea());
    }

}
