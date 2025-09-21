package round;

public class roundHole {
    private double radius;

    public roundHole(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return this.radius;
    }

    public boolean fits(roundPeg peg){
        boolean result;
        result = (this.radius > peg.getRadius());
        return result;
    }
}
