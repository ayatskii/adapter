package triangle;

public class trianglePeg {
    private double sideA;
    private double sideB;
    private double sideC;
    private double area;

    public trianglePeg(double sideA, double sideB, double sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
        double halfPerimeter = (sideA + sideB + sideC)/2;
        this.area = Math.sqrt(halfPerimeter*(halfPerimeter-sideA)*(halfPerimeter-sideB)*(halfPerimeter-sideC));
    }

    public double getArea() {
        return this.area;
    }
    public double getMultiplicationSides(){
        return this.sideA*this.sideB*this.sideC*this.sideA;
    }
}
