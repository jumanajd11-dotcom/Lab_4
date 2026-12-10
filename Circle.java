public class Circle extends Shape {
    public double radius; //Instant Variable (private)

    public Circle(){

    }

    public Circle(double radius){
        this.radius=radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double calculateArea(){
        double circleArea;
        circleArea = Math.PI * radius * radius;
       return circleArea;
    }

    public double calculateCircumference(){
        double circumferenceCircle;
        circumferenceCircle = 2 * Math.PI * radius;
        return circumferenceCircle;
    }
}
